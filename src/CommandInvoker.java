import java.util.HashMap;
import java.util.Map;

public class CommandInvoker {
    private final Map <String,Command> commands = new HashMap<>();

    public void registerCommand(Command command){
        commands.put(command.getName(), command);
    }

    public void execute(String name){
        commands.get(name).execute();
    }
}

