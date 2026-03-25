package ListOfCommands;

import Classes.Flat;
import Managers.Validation;

import java.util.ArrayList;

import static Managers.CommandInvoker.collectionManager;

public class AddIfMin implements Command {
    String information = "add_if_min {element} : добавить новый элемент в коллекцию, если его значение меньше, чем у наименьшего элемента этой коллекции";

    @Override
    public void execute(String... args) {
        Flat flat = Validation.checkValidation();
        ArrayList<Flat> collection = new ArrayList<>();
        collection.addAll(collectionManager.getCollectionFlat());

        for (Flat el : collection) {
            if (flat.compareTo(el) < 0) {
                collectionManager.addCollections(flat);
                System.out.println("Элемент добавлен в коллекцию, id = " + flat.getId());
            } else {
                System.out.println("id текущего элемента больше id минимального элемента в коллекции");
            }
        }

        if (collection.isEmpty()) {
            collectionManager.addCollections(flat);
            System.out.println("Элемент добавлен в коллекцию, id = " + flat.getId());
        }
    }

    @Override
    public String getName() {
        return "add_if_min";
    }

    @Override
    public String getInf() {
        return information;
    }
}
