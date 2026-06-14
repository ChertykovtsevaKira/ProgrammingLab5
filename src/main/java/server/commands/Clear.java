package server.commands;

import packet.Request;
import packet.Response;


import static server.managers.CommandInvoker.collectionManager;


public class Clear implements Command {
    private final String info = "clear : очистить коллекцию";

    @Override
    public Response execute(Request request) {
        if (collectionManager.getSizeCollection() > 0) {
            collectionManager.clearCollection();
            return new Response(200, "Коллекция очищена", null);
        } else {
            return new Response(200, "Коллекция уже пуста", null);
        }
    }



    @Override
    public String getName() {
        return "clear";
    }

    @Override
    public String getInf() {
        return info;
    }
}