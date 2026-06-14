package client.commands;
import packet.Request;
import packet.Response;
import java.io.*;
import java.nio.channels.SocketChannel;
import java.util.HashSet;
import java.util.Set;

import static client.ClientMain.*;
import static client.managers.CommandInvoker.commandInvoker;


public class ExecuteScript implements Command {
    private static final Set<String> executingFiles = new HashSet<>();
    private final String info = "execute_script file_name : считать и исполнить скрипт из указанного файла";

    @Override
    public void execute(SocketChannel channel, String... args) throws IOException {
        if (args.length < 1 || args[0].isEmpty()) {
            System.out.println("Ошибка: синтаксис команды: execute_script <file_name>");
            return;
        }
        String fileName = args[0];
        File file = new File(fileName);

        if (!file.exists()) {
            System.out.println("Ошибка: файл '" + fileName + "' не найден");
            return;
        }

        String absolutePath = file.getAbsolutePath();

        if (executingFiles.contains(absolutePath)) {
            System.out.println("Ошибка: обнаружена рекурсия в скрипте '" + fileName + "'");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            executingFiles.add(absolutePath);
            System.out.println("Начало выполнения скрипта: " + fileName);

            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }

                if (line.startsWith("{") || line.startsWith("add {") || line.startsWith("update_id {")) {
                    String[] parts = line.split("\\s+", 2);
                    String commandName = parts[0];
                    String jsonData = parts.length > 1 ? parts[1] : "";
                    sendRequest(new Request(commandName, jsonData, null));
                    Response response = receiveResponse();
                    if (response != null) {
                        System.out.println(response.getMessage());
                    }
                } else {
                    String[] parts = line.split("\\s+", 2);
                    commandInvoker.execute(channel, parts);
                }
            }

            System.out.println("\nСкрипт '" + fileName + "' выполнен");
        } catch (FileNotFoundException e) {
            System.out.println("Ошибка: файл не найден - " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
        } finally {
            executingFiles.remove(absolutePath);
        }
    }

    @Override
    public String getName() {
        return "execute_script";
    }

    @Override
    public String getInf() {
        return info;
    }


}