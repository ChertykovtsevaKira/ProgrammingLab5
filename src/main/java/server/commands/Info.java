package server.commands;

import packet.Request;
import packet.Response;

import static server.managers.CommandInvoker.collectionManager;


public class Info implements Command {
    private final String info = "info : информация о коллекции";

    @Override
    public Response execute(Request request) {
        return new Response(200, collectionManager.getInfo(), null);
    }


    @Override
    public String getName() {
        return "info";
    }

    @Override
    public String getInf() {
        return info;
    }
}