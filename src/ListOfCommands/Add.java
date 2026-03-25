package ListOfCommands;

import Classes.Flat;
import Managers.Validation;

import static Managers.CommandInvoker.collectionManager;


public class Add implements Command {
    String information = "add {element} : добавить новый элемент в коллекцию";

    @Override
    public void execute(String... args) {
        Flat flat = Validation.checkValidation();
        collectionManager.addCollections(flat);
        System.out.println("Элемент добавлен в коллекцию, id = " + flat.getId());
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