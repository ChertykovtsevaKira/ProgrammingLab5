package ListOfCommands;

public class RemoveLower implements Command{
    String information = "remove_lower {element} : удалить из коллекции все элементы, меньшие, чем заданный";
    @Override
    public void execute(String ... args) {
        System.out.println("remove_lower works");
    }

    @Override
    public String getName() {
        return "remove_lower";
    }
    @Override
    public String getInf(){
        return information;
    }
}
