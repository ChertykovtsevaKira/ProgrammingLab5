package server.commands;

import packet.Request;
import packet.Response;

import java.io.*;
import java.nio.channels.SocketChannel;

public class Read implements Command {
    private final String info = "read filename : считать содержимое файла";

    @Override
    public Response execute(Request request) {
        String filename = request.getArgument();
        if (filename == null || filename.isEmpty()) {
            return new Response(400, "Не указан аргумент filename", null);
        }

        try {
            File file = new File(filename);
            if (!file.exists()) {
                return new Response(404, "Файл не найден: " + filename, null);
            }
            if (file.length() == 0) {
                return new Response(200, "Файл пуст", null);
            }

            StringBuilder content = new StringBuilder();
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    content.append(line).append("\n");
                }
            }
            return new Response(200, content.toString(), null);

        } catch (IOException e) {
            return new Response(500, "Ошибка чтения файла: " + e.getMessage(), null);
        }
    }


    @Override
    public String getName() {
        return "read";
    }

    @Override
    public String getInf() {
        return info;
    }
}