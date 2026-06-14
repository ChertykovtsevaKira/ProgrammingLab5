package client.managers;

import client.commands.Command;
import java.io.IOException;
import java.nio.channels.SocketChannel;
import java.util.HashMap;
import java.util.Map;

public class CommandInvoker {
    private final Map<String, Command> commands = new HashMap<>();
    public static CommandInvoker commandInvoker = new CommandInvoker();

    public void registerCommand(Command command) {
        commands.put(command.getName(), command);
    }

    public void execute(SocketChannel channel, String[] args) throws IOException {
        if (args.length == 0) return;

        String commandName = args[0];
        Command command = commands.get(commandName);

        if (command == null) {
            System.out.println("Нераспознана команда: " + commandName);
            return;
        }

        String[] commandArgs = args.length > 1 ? new String[]{args[1]} : new String[]{};
        command.execute(channel, commandArgs);
    }
}