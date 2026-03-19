package ListOfCommands;

public class UpdateId implements Command{
    String information = "update id {element} : обновить значение элемента коллекции, id которого равен заданному";
    @Override
    public void execute(String ... args) {
        System.out.println("updateId works");
    }

    @Override
    public String getName() {
        return "updateId";
    }
    @Override
    public String getInf(){
        return information;}
}
