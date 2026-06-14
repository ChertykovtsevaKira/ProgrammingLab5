package server.commands;

import packet.Request;
import packet.Response;
import packet.classes.Flat;

import java.io.IOException;
import java.nio.channels.SocketChannel;
import java.util.ArrayList;
import java.util.List;

import static server.managers.CommandInvoker.collectionManager;

public class RemoveLower implements Command {
    private final String info = "remove_lower id : удалить из коллекции все элементы, меньшие, чем заданный";

    @Override
    public Response execute(Request request) {
        String arg = request.getArgument();
        if (arg == null || arg.isEmpty()) {
            return new Response(400, "Не указан аргумент id", null);
        }

        try {
            Long id = Long.parseLong(arg);
            List<Flat> removed = new ArrayList<>();

            for (Flat flat : collectionManager.getSortedCollection()) {
                if (flat.getId() < id) {
                    collectionManager.removeById(flat.getId());
                    removed.add(flat);
                }
            }

            if (removed.isEmpty()) {
                return new Response(200, "Нет элементов меньше " + id, null);
            } else {
                return new Response(200, "Удалено элементов: " + removed.size(), removed);
            }
        } catch (NumberFormatException e) {
            return new Response(400, "Неправильный формат данных, введите число", null);
        }
    }


    @Override
    public String getName() {
        return "remove_lower";
    }

    @Override
    public String getInf() {
        return info;
    }
}
