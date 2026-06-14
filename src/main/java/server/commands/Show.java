package server.commands;


import packet.Request;
import packet.Response;
import packet.classes.Flat;

import java.util.ArrayList;
import java.util.List;

import static server.managers.CommandInvoker.collectionManager;
import static server.managers.ServerLogger.logger;

public class Show implements Command {

    private final String info = "show : вывести в стандартный поток вывода все элементы коллекции в строковом представлении";

    @Override
    public Response execute(Request request) {
        logger.info("Выполнение команды show");
        List<Flat> collection = new ArrayList<>(collectionManager.getCollection());

        if (collectionManager.getSizeCollection() == 0) {
            return new Response(200, "Коллекция пуста", null);
        }

        String formattedCollection = collectionManager.getSortedCollectionFlat();
        logger.info("Выведено {} элементов", collectionManager.getSizeCollection());

        return new Response(200, "Элементы коллекции:\n" + formattedCollection, collection);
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