package ListOfCommands;

public class PrintDescending implements Command{
    String information = "print_descending : вывести элементы коллекции в порядке убывания";

    @Override
    public void execute(String ... args) {
        System.out.println("print_descending");
    }

    @Override
    public String getName() {
        return "print_descending";
    }
    @Override
    public String getInf(){
        return information;
    }
}
