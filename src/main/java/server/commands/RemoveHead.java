package server.commands;

import packet.Request;
import packet.Response;
import packet.classes.Flat;

import java.io.IOException;
import java.nio.channels.SocketChannel;
import java.util.Collections;

import static server.managers.CommandInvoker.collectionManager;


public class RemoveHead implements Command {
    private final String info = "remove_head : вывести первый элемент коллекции и удалить его";

    @Override
    public Response execute(Request request) {
        if (collectionManager.getSizeCollection() > 0) {
            Flat head = collectionManager.removeHead();
            String message = "Элемент удален: id=" + head.getId() +
                    ", name=" + head.getName() +
                    ", area=" + head.getArea();
            return new Response(200, message, Collections.singletonList(head));
        } else {
            return new Response(200, "Коллекция пуста", null);
        }
    }


    @Override
    public String getName() {
        return "remove_head";
    }

    @Override
    public String getInf() {
        return info;
    }
}
