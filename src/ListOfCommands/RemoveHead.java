package ListOfCommands;
public class RemoveHead implements Command {
    String information = "remove_head : вывести первый элемент коллекции и удалить его";
    @Override
    public void execute(String ... args) {
        System.out.println("remove_head works");
    }

    @Override
    public String getName() {
        return "remove_head";
    }
    @Override
    public String getInf(){
        return information;
    }
}
