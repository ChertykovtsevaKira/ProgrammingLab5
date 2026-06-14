package server.commands;

import packet.Request;
import packet.Response;

import java.io.IOException;
import java.nio.channels.SocketChannel;

import static server.ServerMain.commandInvoker;

public class Help implements Command {
    private final String info = "help : вывести справку по доступным командам";

    @Override
    public Response execute(Request request) {
        StringBuilder sb = new StringBuilder();
        for (Command cmd : commandInvoker.getCommands().values()) {
            sb.append(cmd.getInf()).append("\n");
        }
        return new Response(200, sb.toString(), null);
    }


    @Override
    public String getName() {
        return "help";
    }

    @Override
    public String getInf() {
        return info;
    }
}