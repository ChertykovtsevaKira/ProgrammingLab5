package client.commands;

import packet.Request;
import packet.Response;
import java.io.IOException;
import java.nio.channels.SocketChannel;

import static client.ClientMain.*;

public class Info implements Command {
    private final String info = "info : информация о коллекции";

    @Override
    public void execute(SocketChannel channel, String... args) throws IOException {
        try {
            sendRequest(new Request("info", null, null));
            Response response = receiveResponse();
            if (response != null) {
                System.out.println(response.getMessage());
            }

        } catch (IOException e) {
            System.err.println("IOException: " + e.getMessage());
            e.printStackTrace();
            throw e;
        } catch (Exception e) {
            System.err.println("Ошибка " + e.getClass().getName() + e.getMessage());
            throw new IOException("Ошибка выполнения команды", e);
        }
    }

    @Override
    public String getName() {
        return "info";
    }

    @Override
    public String getInf() {
        return info;
    }

}