package server.commands;

import packet.Request;
import packet.Response;

import java.io.IOException;
import java.nio.channels.SocketChannel;

import static server.managers.ServerLogger.logger;

public class Exit implements Command {
    ;
    private final String info = "exit : завершить работу клиентского приложения";

    @Override
    public Response execute(Request request) {
        logger.info("Клиент отправил команду exit");
        return new Response(200, "Завершение работы", null);
    }


    @Override
    public String getName() {
        return "exit";
    }

    @Override
    public String getInf() {
        return info;
    }
}
