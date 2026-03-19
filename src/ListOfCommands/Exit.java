package ListOfCommands;

public class Exit implements Command{
    String information = "exit : завершить программу (без сохранения в файл)";
    @Override
    public void execute(String ... args) {
        System.out.println("exit works");
    }

    @Override
    public String getName() {
        return "exit";
    }
    @Override
    public String getInf(){
        return information;
    }
}
