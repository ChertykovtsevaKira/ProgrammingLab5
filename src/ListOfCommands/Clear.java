package ListOfCommands;

public class Clear implements Command {
    String information = "clear : очистить коллекцию";
    @Override
    public void execute(String ... args) {
        System.out.println("Clear works");
    }

    @Override
    public String getName() {
        return "Clear";
    }
    @Override
    public String getInf(){
        return information;
    }
}
