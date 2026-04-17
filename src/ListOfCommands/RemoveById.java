package ListOfCommands;

import Managers.CollectionManager;

import java.util.Scanner;

import static Managers.CommandInvoker.collectionManager;

public class RemoveById implements Command {
    static Scanner scanner = new Scanner(System.in);
    String information = "remove_by_id id : удалить элемент из коллекции по его id";

    @Override
    public void execute(String... args) {
        try {
            if (args.length != 1) {
                System.out.println("Неверное количество аргументов");
                return;
            }
            Long newid = Long.parseLong(args[0]);
            boolean flag = collectionManager.removeById(newid);
            System.out.println("Элемент с id: " + newid + " удален");
            if (!flag) {
                System.out.println("Элемента с id:" + newid +  "нет");
            }
        } catch (NumberFormatException e) {
            System.out.println("Ошибка ввода, введите число, которое является id");
        }
    }

    @Override
    public String getName() {
        return "remove_by_id";
    }

    @Override
    public String getInf() {
        return information;
    }
}
