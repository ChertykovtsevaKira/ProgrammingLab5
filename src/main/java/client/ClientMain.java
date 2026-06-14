package client;

import packet.Request;
import packet.Response;
import client.commands.*;
import java.io.*;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;
import java.util.Scanner;

import static client.managers.CommandInvoker.commandInvoker;


public class ClientMain {
    private static final String HOST = "localhost";
    private static final int PORT = 11111;
    public static SocketChannel server = null;


    public static void load() {
        commandInvoker.registerCommand(new Info());
        commandInvoker.registerCommand(new Add());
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
        commandInvoker.registerCommand(new AddIfMin());
        commandInvoker.registerCommand(new Exit());
        commandInvoker.registerCommand(new ExecuteScript() );
        commandInvoker.registerCommand(new FilterValues());

    }

    public static void main(String[] args) {
        load();
        connectToServer();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            try {
                if (server == null || !server.isOpen() || !server.isConnected()) {
                    System.out.println("Соединение не установленр");
                    connectToServer();
                }
                System.out.print("> ");

                String line;
                try {
                    line = scanner.nextLine();
                } catch (java.util.NoSuchElementException e) {
                    System.out.println(" Завершение работы");
                    break;
                }

                if (line.equalsIgnoreCase("exit")) break;
                String[] parts = line.trim().split("\\s+", 2);
                commandInvoker.execute(server, parts);
            } catch (IOException e) {
                System.out.println("Ошибка: " + e.getMessage());
                connectToServer();
            }
        }

        try {
            if (server != null) server.close();
        } catch (IOException e) {
        }
    }

    private static void connectToServer() {


            try {
                if (server != null && server.isOpen()) {
                    server.close();
                }
                server = SocketChannel.open();
                server.configureBlocking(false); // Неблокирующий режим
                server.connect(new InetSocketAddress(HOST, PORT));
                while (!server.finishConnect()) {
                    Thread.sleep(10);
                }

                System.out.println("Подключён к серверу " + HOST + ":" + PORT);
            } catch (IOException | InterruptedException e) {
                System.out.println("Не удалось подключиться к серверу" + e.getMessage());
                System.exit(1);
            }
        }

    public static void sendRequest(Request request) throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ObjectOutputStream oos = new ObjectOutputStream(baos);
        oos.writeObject(request);
        oos.flush();
        byte[] data = baos.toByteArray();

        ByteBuffer buffer = ByteBuffer.allocate(4 + data.length);
        buffer.putInt(data.length);
        buffer.put(data);
        buffer.flip();

        while (buffer.hasRemaining()) {
            server.write(buffer);
        }
    }

    public static Response receiveResponse() throws IOException {
        ByteBuffer lengthBuffer = ByteBuffer.allocate(4);
        while (lengthBuffer.hasRemaining()) {
            if (server.read(lengthBuffer) == 0) {
                try { Thread.sleep(10); } catch (InterruptedException e) {}
                continue;
            }
        }

        lengthBuffer.flip();
        int length = lengthBuffer.getInt();
        ByteBuffer dataBuffer = ByteBuffer.allocate(length);

        while (dataBuffer.hasRemaining()) {
            if (server.read(dataBuffer) == 0) {
                try { Thread.sleep(10); } catch (InterruptedException e) {}
                continue;
            }
        }

        try {
            byte[] data = dataBuffer.array();
            ByteArrayInputStream bais = new ByteArrayInputStream(data);
            ObjectInputStream ois = new ObjectInputStream(bais);
            return (Response) ois.readObject();
        } catch (ClassNotFoundException e) {
            return null;
        }
    }
}