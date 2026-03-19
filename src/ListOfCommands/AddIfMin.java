package ListOfCommands;
public class AddIfMin implements Command {
    String information = "add_if_min {element} : добавить новый элемент в коллекцию, если его значение меньше, чем у наименьшего элемента этой коллекции";

    @Override
    public void execute(String ... args) {
        System.out.println("addIfMin works");
    }

    @Override
    public String getName() {
        return "addIfMin";
    }
    @Override
    public String getInf(){
        return information;
    }
}
