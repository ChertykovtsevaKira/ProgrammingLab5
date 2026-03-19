package ListOfCommands;
public class Save implements Command{
    String information = "save : сохранить коллекцию в файл";
    @Override
    public void execute(String ... args) {
        System.out.println("save works");
    }

    @Override
    public String getName() {
        return "save";
    }
    @Override
    public String getInf(){
        return information;
    }
}
