import ListOfCommands.*;
import Managers.CommandInvoker;


import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        var arg = args[0];



    CommandInvoker commandInvoker = new CommandInvoker();
    commandInvoker.registerCommand(new Info());
    commandInvoker.registerCommand(new Read());
    commandInvoker.registerCommand(new Help());
    commandInvoker.registerCommand(new Add());
    commandInvoker.registerCommand(new Show());

        while (true){
            try {
                String commandName = scanner.nextLine();
                System.out.println(commandName);
                commandInvoker.execute(commandName);

            }
        catch (NullPointerException e){
                System.out.println("Некорректный ввод команды. Попробуйте еще раз: " + e);

        }

        }
    }
}