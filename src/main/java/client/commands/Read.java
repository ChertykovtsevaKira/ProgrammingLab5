package client.commands;

import packet.Request;
import packet.Response;

import java.io.IOException;
import java.nio.channels.SocketChannel;

import static client.ClientMain.*;

public class Read implements Command {
    private final String info = "read {filename} : считать содержимое файла на сервере";

    @Override
    public void execute(SocketChannel channel, String... args) throws IOException {
        if (args.length < 1) {
            System.out.println("Использование: read <имя_файла>");
            return;
        }

        try {
            String filename = args[0];
            sendRequest(new Request("read", filename, null));
            Response response = receiveResponse();

            if (response != null) {
                System.out.println(response.getMessage());
            }
        } catch (Exception e) {
            System.err.println("Ошибка: " + e.getMessage());
            throw new IOException("Ошибка соединения", e);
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
