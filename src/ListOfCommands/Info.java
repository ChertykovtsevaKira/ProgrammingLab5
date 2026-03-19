package ListOfCommands;

public class Info implements Command {
    String information = "info: вывести в стандартный поток вывода информацию о коллекции (тип, дата инициализации, количество элементов и т.д.)";

    @Override
    public void execute(String ... args) {
        System.out.println("info works");
    }

    @Override
    public String getName() {
        return "info";
    }
    @Override
    public String getInf(){
        return information;
    }

    }


