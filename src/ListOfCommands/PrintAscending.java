package ListOfCommands;

public class PrintAscending implements Command{
    String information = "print_ascending : вывести элементы коллекции в порядке возрастания";

    @Override
    public void execute(String ... args) {
        System.out.println("print_ascending");
    }

    @Override
    public String getName() {
        return "print_ascending";
    }
    @Override
    public String getInf(){
        return information;
    }

}
