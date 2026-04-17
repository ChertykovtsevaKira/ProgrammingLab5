package ListOfCommands;

import Classes.Flat;

import java.util.ArrayList;

import static Managers.CommandInvoker.collectionManager;

public class Show implements Command {
    String information = "show : вывести в стандартный поток вывода все элементы коллекции в строковом представлении";

    @Override
    public void execute(String... args) {
        if (collectionManager.getSizeCollection() > 0) {
            collectionManager.showCollection();

        } else {
            System.out.println("Коллекция пуста");
        }

    }


    @Override
    public String getName() {
        return "show";
    }

    @Override
    public String getInf() {
        return information;
    }
}
