package server.managers;

import packet.Request;
import packet.Response;
import server.commands.Command;

import java.util.HashMap;
import java.util.Map;

public class CommandInvoker {
    private final Map<String, Command> commands;
    public  static CollectionManager collectionManager = new CollectionManager();

    public CommandInvoker() {
        this.commands = new HashMap<>();
    }

    public void registerCommand(Command command) {
        commands.put(command.getName(), command);
    }

    public Response execute(Request request) {
        String commandName = request.getCommandName();
        server.commands.Command command = commands.get(commandName);

        if (command == null) {
            return new Response(400, "Команда не найдена: " + commandName, null);
        }

        try {
            return command.execute(request);
        } catch (Exception e) {
            return new Response(500, "Ошибка выполнения команды: " + e.getMessage(), null);
        }
    }


    public Map<String, Command> getCommands() {
        return commands;
    }
}