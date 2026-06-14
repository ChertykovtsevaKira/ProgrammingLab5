package server.commands;

import packet.Request;
import packet.Response;

import java.io.IOException;
import java.nio.channels.SocketChannel;


import static server.managers.CommandInvoker.collectionManager;
import static server.managers.ServerLogger.logger;

public class PrintDescending implements Command {
    private final String info = "print_descending : вывести элементы коллекции в порядке убывания";

    @Override
    public Response execute(Request request) {
        logger.info("Выполнение команды print_descending");

        if (collectionManager.getSizeCollection() == 0) {
            logger.info("Коллекция пуста");
            return new Response(200, "Коллекция пуста", null);
        }

        String formattedCollection = collectionManager.getReversedCollectionFlat();
        logger.info("Выведено {} элементов в порядке убывания", collectionManager.getSizeCollection());

        return new Response(200, "Элементы в порядке убывания:\n" + formattedCollection, null);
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