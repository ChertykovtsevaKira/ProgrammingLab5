package client.commands;

import packet.Request;
import packet.Response;
import packet.classes.Flat;
import java.io.IOException;
import java.nio.channels.SocketChannel;
import java.util.List;

import static client.ClientMain.*;

public class PrintDescending implements Command {
    private final String info = "print_descending : вывести элементы в порядке убывания";

    @Override
    public void execute(SocketChannel channel, String... args) throws IOException {
        try {
            sendRequest(new Request("print_descending"));
            Response response = receiveResponse();

            if (response != null) {
                System.out.println(response.getMessage());
                @SuppressWarnings("unchecked")
                List<Flat> data = (List<Flat>) response.getData();
                if (data != null && !data.isEmpty()) {
                    data.forEach(System.out::println);
                }
            }
        } catch (Exception e) {
            System.err.println("Ошибка: " + e.getMessage());
            throw new IOException("Ошибка соединения", e);
        }
    }

    @Override
    public String getName() {
        return "print_descending";
    }

    @Override
    public String getInf() {
        return info;
    }

}
