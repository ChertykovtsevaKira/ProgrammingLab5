package server.commands;

import packet.Request;
import packet.Response;

import java.io.IOException;
import java.nio.channels.SocketChannel;

import static server.managers.CommandInvoker.collectionManager;

public class RemoveById implements Command {
    private final String info = "remove_by_id id : удалить элемент из коллекции по его id";

    @Override
    public Response execute(Request request) {
        String arg = request.getArgument();
        if (arg == null || arg.isEmpty()) {
            return new Response(400, "Не указан аргумент id", null);
        }

        try {
            Long id = Long.parseLong(arg);
            boolean removed = collectionManager.removeById(id);
            if (removed) {
                return new Response(200, "Элемент с id: " + id + " удален", null);
            } else {
                return new Response(404, "Элемента с id: " + id + " нет", null);
            }
        } catch (NumberFormatException e) {
            return new Response(400, "Ошибка ввода, введите число, которое является id", null);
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
