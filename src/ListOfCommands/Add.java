package ListOfCommands;

import Classes.Flat;
import Managers.Validation;

import static Managers.CommandInvoker.collectionManager;


public class Add implements Command {
    String information = "add {element} : добавить новый элемент в коллекцию";
    public static Boolean scriptMode = false;

    @Override
    public void execute(String... args) {
        if (scriptMode == true) {
            if (args.length == 0) {
                System.out.println("Неверное колличество аргументов, введите строку в формате json");
            }
            collectionManager.addForExecute(args[0]);
        } else {
            Flat flat = Validation.checkValidation();
            collectionManager.addCollections(flat);
            System.out.println("Элемент добавлен в коллекцию, id = " + flat.getId());
        }
    }

    @Override
    public String getName() {
        return "add";
    }

    @Override
    public String getInf() {
        return information;
    }
}