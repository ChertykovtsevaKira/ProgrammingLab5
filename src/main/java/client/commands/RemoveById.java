package client.commands;

import packet.Request;
import packet.Response;

import java.io.IOException;
import java.nio.channels.SocketChannel;

import static client.ClientMain.*;

public class RemoveById implements Command {
    private final String info = "remove_by_id id : удалить элемент по id";

    @Override
    public void execute(SocketChannel channel, String... args) throws IOException {
        if (args.length != 1) {
            System.out.println("Неверное количество аргументов");
            return;
        }

        try {
            String id = args[0];
            sendRequest(new Request("remove_by_id", id, null));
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
        return "remove_by_id";
    }

    @Override
    public String getInf() {
        return info;
    }

}
