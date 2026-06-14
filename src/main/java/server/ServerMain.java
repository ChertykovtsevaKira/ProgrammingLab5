package server;

import packet.Request;
import packet.Response;
import server.commands.*;
import server.managers.CommandInvoker;
import server.managers.ServerLogger;
import server.modules.ReadModule;
import server.modules.WriteModule;
import packet.classes.Flat;

import java.io.*;
import java.net.InetSocketAddress;
import java.nio.channels.*;
import java.util.*;

import org.slf4j.Logger;

import static server.managers.CommandInvoker.collectionManager;

public class ServerMain {
    private static final int PORT = 11111;
    private static final int SELECT_TIMEOUT = 100;

    public static CommandInvoker commandInvoker = new CommandInvoker();
    private static Scanner consoleScanner;
    private static final Logger logger = ServerLogger.getLogger(ServerMain.class);

    public static void main(String[] args) {
        parseArguments(args);
        logger.info("Запуск сервера");
        registerCommands();
        saveOnShutdown();

        String filename = System.getenv("VAR");
        if (filename != null && !filename.isEmpty()) {
            logger.info("Загрузка коллекции из файла: {}", filename);
            try {
                collectionManager.upload(filename);
            } catch (Exception e) {
                logger.error("Ошибка загрузки: {}", e.getMessage());
                System.out.println("Файл коллекции повреждён");
            }
        }

        logger.info("Сервер запущен на порту {}", PORT);
        System.out.println("Введите 'save' для сохранения");

        consoleScanner = new Scanner(System.in);

        try {
            Selector selector = Selector.open();
            ServerSocketChannel serverChannel = ServerSocketChannel.open();
            serverChannel.configureBlocking(false);
            serverChannel.bind(new InetSocketAddress(PORT));
            serverChannel.register(selector, SelectionKey.OP_ACCEPT);

            ReadModule readModule = new ReadModule();
            WriteModule writeModule = new WriteModule();

            logger.info("Ожидание подключений...");

            while (true) {
                try {
                    checkConsoleInput();

                    int readyChannels = selector.select(SELECT_TIMEOUT);

                    if (readyChannels > 0) {
                        Set<SelectionKey> selectedKeys = selector.selectedKeys();
                        Iterator<SelectionKey> iterator = selectedKeys.iterator();

                        while (iterator.hasNext()) {
                            SelectionKey key = iterator.next();
                            iterator.remove();

                            try {
                                if (key.isValid() && key.isAcceptable()) {
                                    acceptClient(serverChannel, selector);
                                } else if (key.isValid() && key.isReadable()) {
                                    handleClient((SocketChannel) key.channel(), readModule, writeModule, key);
                                }
                            } catch (Exception e) {
                                logger.error("Ошибка обработки ключа: {}", e.getMessage());
                                try {
                                    key.cancel();
                                    if (key.channel() instanceof SocketChannel) {
                                        ((SocketChannel) key.channel()).close();
                                    }
                                } catch (IOException ex) {
                                }
                            }
                        }
                    }
                } catch (IOException e) {
                    logger.error("Ошибка в главном цикле: {}", e.getMessage());
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        } catch (IOException e) {
            logger.error("Критическая ошибка сервера: {}", e.getMessage(), e);
            System.exit(1);
        }
    }

    private static void acceptClient(ServerSocketChannel serverChannel, Selector selector) {
        try {
            SocketChannel clientChannel = serverChannel.accept();
            if (clientChannel != null) {
                clientChannel.configureBlocking(false);
                clientChannel.register(selector, SelectionKey.OP_READ);
                logger.info("Подключился клиент: {}", clientChannel.getRemoteAddress());
            }
        } catch (IOException e) {
            logger.error("Ошибка принятия подключения: {}", e.getMessage());
        }
    }

    private static void handleClient(SocketChannel clientChannel, ReadModule readModule,
                                     WriteModule writeModule, SelectionKey key) {
        try {
            Request request = readModule.read(clientChannel);

            if (request == null) {
                return;
            }

            logger.info("Запрос: {}", request.getCommandName());

            Response response = commandInvoker.execute(request);
            logger.info("Ответ: статус={}", response.getStatus());

            writeModule.write(clientChannel, response);

            if ("exit".equalsIgnoreCase(request.getCommandName())) {
                closeClient(clientChannel, key);
            }

        } catch (Exception e) {
            logger.error("Ошибка обработки запроса от клиента: ", e);

            try {
                Response errorResponse = new Response(500, "ошибка сервера: " + e.getClass().getSimpleName(), null);
                writeModule.write(clientChannel, errorResponse);
            } catch (IOException writeEx) {
                logger.error("Не удалось отправить ошибку клиенту: {}", writeEx.getMessage());
            }

            closeClient(clientChannel, key);
        }
    }

    private static void closeClient(SocketChannel clientChannel, SelectionKey key) {
        try {
            String addr = getRemoteAddress(clientChannel);
            if (clientChannel != null && clientChannel.isOpen()) {
                clientChannel.close();
            }
            key.cancel();
            logger.info("Закрыто соединение: {}", addr);
        } catch (IOException e) {
            logger.error("Ошибка закрытия: {}", e.getMessage());
        }
    }

    private static String getRemoteAddress(SocketChannel channel) {
        try {
            return channel != null ? channel.getRemoteAddress().toString() : "unknown";
        } catch (IOException e) {
            return "unknown";
        }
    }

    private static void parseArguments(String[] args) {
        for (int i = 0; i < args.length; i++) {
            if (args[i].equals("--log-level") && i + 1 < args.length) {
                ServerLogger.setLogLevel(args[i + 1]);
            }
        }
    }

    private static void checkConsoleInput() {
        try {
            if (System.in.available() > 0) {
                String line = consoleScanner.nextLine().trim();
                if ("save".equalsIgnoreCase(line)) {
                    executeSave();
                }
            }
        } catch (IOException e) {
        }
    }

    private static void executeSave() {
        try {
            String filename = System.getenv("VAR");
            if (filename == null || filename.isEmpty()) {
                System.out.println("VAR не установлена");
                return;
            }

            File file = new File(filename);
            PriorityQueue<Flat> collection = collectionManager.getCollection();

            com.fasterxml.jackson.databind.ObjectMapper mapper =
                    new com.fasterxml.jackson.databind.ObjectMapper();
            mapper.registerModule(new com.fasterxml.jackson.datatype.jsr310.JavaTimeModule());
            mapper.enable(com.fasterxml.jackson.databind.SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

            String json = mapper.writeValueAsString(collection);
            try (PrintWriter writer = new PrintWriter(file)) {
                writer.print(json);
            }

            System.out.println("Сохранено: " + collection.size() + " элементов");
            logger.info("Коллекция сохранена");
        } catch (Exception e) {
            System.out.println("Ошибка сохранения: " + e.getMessage());
        }
    }

    private static void registerCommands() {
        commandInvoker.registerCommand(new Info());
        commandInvoker.registerCommand(new Add());
        commandInvoker.registerCommand(new AddIfMin());
        commandInvoker.registerCommand(new Clear());
        commandInvoker.registerCommand(new FilterContainsName());
        commandInvoker.registerCommand(new Help());
        commandInvoker.registerCommand(new PrintAscending());
        commandInvoker.registerCommand(new PrintDescending());
        commandInvoker.registerCommand(new Read());
        commandInvoker.registerCommand(new RemoveById());
        commandInvoker.registerCommand(new RemoveHead());
        commandInvoker.registerCommand(new RemoveLower());
        commandInvoker.registerCommand(new Show());
        commandInvoker.registerCommand(new UpdateId());
        commandInvoker.registerCommand(new Exit());
        commandInvoker.registerCommand(new FilterValues());
    }

    private static void saveOnShutdown() {
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            logger.info("Завершение работы");
            executeSave();
        }));
    }
}