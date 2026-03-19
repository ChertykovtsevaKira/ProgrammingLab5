package Managers;

import ListOfCommands.*;
import java.util.HashMap;
import java.util.Map;

public class CommandInvoker {
    public static CollectionManager collectionManager;
    private final Map<String, Command> commands = new HashMap();

    public void registerCommand(Command command) {
        this.commands.put(command.getName(), command);
    }

    public void execute(String name) {
        ((Command) this.commands.get(name)).execute(new String[0]);
    }


}