package ListOfCommands;

import Managers.CollectionManager;

import static Managers.CommandInvoker.collectionManager;

public class Info implements Command {
    String information = "info: вывести в стандартный поток вывода информацию о коллекции (тип, дата инициализации, количество элементов и т.д.)";

    @Override
    public void execute(String... args) {
        if (collectionManager.getSizeCollection() > 0) {
            System.out.println("Размер коллекции: " + collectionManager.getSizeCollection() + " Время инициализации: " + collectionManager.getInitializationTime() + " Тип коллекции: Flat");
        } else {
            System.out.println("Коллекция пуста");
        }
    }

    @Override
    public String getName() {
        return "info";
    }

    @Override
    public String getInf() {
        return information;
    }

}


