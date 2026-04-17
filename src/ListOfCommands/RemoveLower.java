package ListOfCommands;

import Classes.Flat;

import java.util.Scanner;

import static Managers.CommandInvoker.collectionManager;

public class RemoveLower implements Command {
    static Scanner scanner = new Scanner(System.in);
    String information = "remove_lower {element} : удалить из коллекции все элементы, меньшие, чем заданный";

    @Override
    public void execute(String... args) {
        if (collectionManager.getSizeCollection() > 0) {
            try {
                Long id = Long.parseLong(args[0]);
                for (Flat el : collectionManager.getSortedCollection()) {
                    if (el.getId() < id) {
                        collectionManager.removeById(el.getId());
                        System.out.println("Элемент c id: " + el.getId() + " удален");
                    }
                }
            } catch (NumberFormatException e) {
                System.out.println("Неправильный формат данных, введите число:");
            }
        } else {
            System.out.println("Коллекция пуста");
        }
    }

    @Override
    public String getName() {
        return "remove_lower";
    }

    @Override
    public String getInf() {
        return information;
    }
}
