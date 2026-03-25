package ListOfCommands;

import Classes.Flat;
import Managers.Validation;

import java.util.Scanner;

import static Managers.CommandInvoker.collectionManager;

public class UpdateId implements Command {
    static Scanner scanner = new Scanner(System.in);
    String information = "update id {element} : обновить значение элемента коллекции, id которого равен заданному";

    @Override
    public void execute(String... args) {
        try {
            if (args.length != 1) {
                System.out.println("Неверное количество аргументов");
                return;
            }
            Long newId = Long.parseLong(args[0]);
            collectionManager.UpdateCollection(newId);
        } catch (NumberFormatException e) {
            System.out.println("Неправильный формат данных, введите число:");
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
