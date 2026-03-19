package ListOfCommands;

public class RemoveById implements Command {
    String information = "remove_by_id id : удалить элемент из коллекции по его id";
    @Override
    public void execute(String ... args) {
        System.out.println("removeById works");
    }

    @Override
    public String getName() {
        return "removeById";
    }
    @Override
    public String getInf(){
        return information;
    }
}
