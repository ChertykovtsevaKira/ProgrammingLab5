package ListOfCommands;

import java.util.ArrayList;

public class Help implements Command{
    String information = "help : вывести справку по доступным командам";


    @Override
    public void execute(String ... args) {
        ArrayList myCommands = new ArrayList();
        myCommands.add(new Help().getInf());
        myCommands.add(new Add().getInf());
        myCommands.add(new AddIfMin().getInf());
        myCommands.add(new Clear().getInf());
        myCommands.add(new ExecuteScript().getInf());
        myCommands.add(new Exit().getInf());
        myCommands.add(new FilterContainsName().getInf());
        myCommands.add(new Info().getInf());
        myCommands.add(new PrintAscending().getInf());
        myCommands.add(new PrintDescending().getInf());
        myCommands.add(new Read().getInf());
        myCommands.add(new RemoveById().getInf());
        myCommands.add(new RemoveHead().getInf());
        myCommands.add(new RemoveLower().getInf());
        myCommands.add(new Save().getInf());
        myCommands.add(new Show().getInf());
        myCommands.add(new UpdateId().getInf());
        for (Object element: myCommands){
        System.out.println(element);
        }
    }

    @Override
    public String getName() {
        return "help";
    }

    @Override
    public String getInf(){
        return information;
    }
}
