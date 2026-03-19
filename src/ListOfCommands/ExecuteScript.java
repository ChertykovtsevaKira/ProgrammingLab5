package ListOfCommands;

public class ExecuteScript implements Command{
    String information = "execute_script file_name : считать и исполнить скрипт из указанного файла. В скрипте содержатся команды в таком же виде, в котором их вводит пользователь в интерактивном режиме.";
    @Override
    public void execute(String ... args) {
        System.out.println("executeScript works");
    }

    @Override
    public String getName() {
        return "executeScript";
    }
    @Override
    public String getInf(){
        return information;
    }
}
