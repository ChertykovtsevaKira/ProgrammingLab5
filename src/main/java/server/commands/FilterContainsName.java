package server.commands;

import packet.Request;
import packet.Response;
import packet.classes.Flat;

import java.io.IOException;
import java.nio.channels.SocketChannel;
import java.util.List;
import java.util.stream.Collectors;

import static server.managers.CommandInvoker.collectionManager;


public class FilterContainsName implements Command {
    private final String info = "filter_contains_name name : вывести элементы, значение поля name которых содержит заданную подстроку";

    @Override
    public Response execute(Request request) {
        String name = request.getArgument();
        if (name == null || name.isEmpty()) {
            return new Response(400, "Не указан аргумент name", null);
        }

        List<Flat> filtered = collectionManager.getCollection().stream()
                .filter(flat -> flat.getName() != null && flat.getName().contains(name))
                .collect(Collectors.toList());

        StringBuilder msg = new StringBuilder("Найдено элементов: " + filtered.size() + "\n\n");
        for (int i = 0; i < filtered.size(); i++) {
            msg.append(String.format("%d. %s\n", i + 1, collectionManager.formatFlatToString(filtered.get(i))));
        }
        return new Response(200, msg.toString(), null);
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