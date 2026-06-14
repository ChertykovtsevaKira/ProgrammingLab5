package client.commands;

import packet.Request;
import packet.Response;
import java.io.IOException;
import java.nio.channels.SocketChannel;

import static client.ClientMain.*;

public class Clear implements Command {
    private final String info = "clear : очистить коллекцию";

    @Override
    public void execute(SocketChannel channel, String... args) throws IOException {
        try {
            sendRequest(new Request("clear"));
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
        return "clear";
    }

    @Override
    public String getInf() {
        return info;
    }


}