package ListOfCommands;

public class FilterContainsName implements Command{

    String information = "filter_contains_name name : вывести элементы, значение поля name которых содержит заданную подстроку";

    @Override
    public void execute(String ... args) {
        System.out.println("info works");;
    }

    @Override
    public String getName() {
        return "filter_contains_name";
    }

    @Override
    public String getInf(){
        return information;
    }
}
