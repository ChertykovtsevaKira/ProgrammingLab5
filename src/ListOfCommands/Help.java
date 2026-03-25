package ListOfCommands;

import java.util.ArrayList;
import java.util.Map;

import static runner.Runner.commandInvoker;

public class Help implements Command {
    String information = "help : вывести справку по доступным командам";


    @Override
    public void execute(String... args) {
        Map<String, Command> myCommands = commandInvoker.getCommand();
        for (Command element : myCommands.values()) {
            System.out.println(element.getInf());
        }
    }

    @Override
    public String getName() {
        return "help";
    }

    @Override
    public String getInf() {
        return information;
    }
}
