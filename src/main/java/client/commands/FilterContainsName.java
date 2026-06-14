package client.commands;

import packet.Request;
import packet.Response;
import packet.classes.Flat;
import java.io.IOException;
import java.nio.channels.SocketChannel;
import java.util.List;

import static client.ClientMain.*;

public class FilterContainsName implements Command {
    private final String info = "filter_contains_name name : вывести элементы, содержащие подстроку в name";

    @Override
    public void execute(SocketChannel channel, String... args) throws IOException {
        if (args.length != 1) {
            System.out.println("Неверное количество аргументов");
            return;
        }

        try {
            String name = args[0];
            sendRequest(new Request("filter_contains_name", name, null));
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
        return "filter_contains_name";
    }

    @Override
    public String getInf() {
        return info;
    }

}