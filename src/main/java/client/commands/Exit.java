package client.commands;

import packet.Request;
import packet.Response;
import java.io.IOException;
import java.nio.channels.SocketChannel;

import static client.ClientMain.*;

public class Exit implements Command {
    private final String info = "exit : завершить работу клиентского приложения";

    @Override
    public void execute(SocketChannel channel, String... args) throws IOException {
        System.out.println("Завершение работы...");

        try {
            sendRequest(new Request("exit", null, null));
            Response response = receiveResponse();

            if (response != null) {
                System.out.println(response.getMessage());
            }
        } catch (IOException e) {
            System.out.println("Соединение закрыто");
        }

        if (server != null && server.isOpen()) {
            try {
                server.close();
            } catch (IOException e) {

            }
        }

        System.out.println("Клиент завершил работу");
        System.exit(0);
    }

    @Override
    public String getName() {
        return "exit";
    }

    @Override
    public String getInf() {
        return info;
    }

}