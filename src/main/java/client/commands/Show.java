package client.commands;

import packet.Request;
import packet.Response;
import java.io.IOException;
import java.nio.channels.SocketChannel;

import static client.ClientMain.*;

public class Show implements Command {
    private final String info = "show : вывести все элементы коллекции";

    @Override
    public void execute(SocketChannel channel, String... args) throws IOException {
        sendRequest(new Request("show", null, null));
        Response response = receiveResponse();

        if (response != null) {
            System.out.println(response.getMessage());
        }
    }

    @Override
    public String getName() {
        return "show";
    }

    @Override
    public String getInf() {
        return info;
    }

}