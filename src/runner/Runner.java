package runner;

import ListOfCommands.*;
import Managers.CommandInvoker;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class Runner {
    public static final CommandInvoker commandInvoker = new CommandInvoker();
    public static final Scanner scanner = new Scanner(System.in);

    public Runner() {
        commandInvoker.registerCommand(new Info());
        commandInvoker.registerCommand(new Read());
        commandInvoker.registerCommand(new Help());
        commandInvoker.registerCommand(new Add());
        commandInvoker.registerCommand(new Show());
        commandInvoker.registerCommand(new Exit());
        commandInvoker.registerCommand(new Clear());
        commandInvoker.registerCommand(new RemoveById());
        commandInvoker.registerCommand(new PrintAscending());
        commandInvoker.registerCommand(new PrintDescending());
        commandInvoker.registerCommand(new AddIfMin());
        commandInvoker.registerCommand(new RemoveHead());
        commandInvoker.registerCommand(new RemoveLower());
        commandInvoker.registerCommand(new UpdateId());
        commandInvoker.registerCommand(new ExecuteScript());
        commandInvoker.registerCommand(new FilterContainsName());
        commandInvoker.registerCommand(new Save());
    }

    public void run() {
        Scanner scanner = new Scanner(System.in);

        try {
            while (true) {
                System.out.println("Введите команду: ");
                try {
                    String commandNameAndArgs = scanner.nextLine();
                    String[] c = commandNameAndArgs.trim().split("\\s+");

                    commandInvoker.execute(c);

                } catch (NullPointerException e) {
                    System.out.println("Некорректный ввод команды. Попробуйте еще раз: " + e);
                }

            }
        } catch (NoSuchElementException e) {
            System.out.println("Завершение работы");
        }
    }
}
