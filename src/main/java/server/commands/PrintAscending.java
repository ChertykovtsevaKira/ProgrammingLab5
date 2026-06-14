package server.commands;

import packet.Request;
import packet.Response;


import java.io.IOException;
import java.nio.channels.SocketChannel;


import static server.managers.CommandInvoker.collectionManager;
import static server.managers.ServerLogger.logger;


public class PrintAscending implements Command {
    private final String info = "print_ascending : вывести элементы коллекции в порядке возрастания";

    @Override
    public Response execute(Request request) {
        logger.info("Выполнение команды print_ascending");

        if (collectionManager.getSizeCollection() == 0) {
            logger.info("Коллекция пуста");
            return new Response(200, "Коллекция пуста", null);
        }

        String formattedCollection = collectionManager.getSortedCollectionFlat();
        logger.info("Выведено {} элементов в порядке возрастания", collectionManager.getSizeCollection());
        return new Response(200, "Элементы в порядке возрастания:\n" + formattedCollection, null);
    }


    @Override
    public String getName() {
        return "print_ascending";
    }

    @Override
    public String getInf() {
        return info;
    }
}