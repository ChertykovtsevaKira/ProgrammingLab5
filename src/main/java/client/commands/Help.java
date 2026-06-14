package client.commands;

import packet.Request;
import packet.Response;
import java.io.IOException;
import java.nio.channels.SocketChannel;

import static client.ClientMain.*;

public class Help implements Command {
    private final String info = "help : вывести справку по доступным командам";

    @Override
    public void execute(SocketChannel channel, String... args) throws IOException {
        try {
            sendRequest(new Request("help"));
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
        return "help";
    }

    @Override
    public String getInf() {
        return info;
    }

}
