package ListOfCommands;

public interface Command {
    void execute(String... args);

    String getName();

    String getInf();


}
