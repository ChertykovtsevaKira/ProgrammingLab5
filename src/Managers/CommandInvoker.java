package Managers;

import ListOfCommands.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class CommandInvoker {
    public static CollectionManager collectionManager = new CollectionManager();
    private final Map<String, Command> commands = new HashMap();

    public void registerCommand(Command command) {
        this.commands.put(command.getName(), command);
    }

    public void execute(String[] commands) {
        String[] args = Arrays.copyOfRange(commands, 1, commands.length);

        if (this.commands.containsKey(commands[0]))
            ((Command) this.commands.get(commands[0])).execute(args);
        else
            System.out.println("Нераспознана команда");
    }

    public Map<String, Command> getCommand() {
        return this.commands;
    }
}