package ListOfCommands;


import static ListOfCommands.Add.scriptMode;
import static Managers.CommandInvoker.collectionManager;

public class UpdateId implements Command {
    String information = "update id {element} : обновить значение элемента коллекции, id которого равен заданному";

    @Override
    public void execute(String... args) {
        if (scriptMode == true) {
            if (args.length == 0) {
                System.out.println("неправильное количество аргументов, введите строку в формате json");
                return;
            }
            collectionManager.updateIdForExecute(args[0]);

        } else {
            try {
                if (args.length != 1) {
                    System.out.println("Неверное количество аргументов");
                    return;
                }
                Long newId = Long.parseLong(args[0]);
                collectionManager.UpdateCollection(newId);
            } catch (NumberFormatException e) {
                System.out.println("Неправильный формат данных, введите число, которое может быть id:");
            }
        }
    }

    @Override
    public String getName() {
        return "update_id";
    }

    @Override
    public String getInf() {
        return information;
    }
}
