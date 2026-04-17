import ListOfCommands.*;
import java.util.NoSuchElementException;
import static Managers.CommandInvoker.commandInvoker;
import static Managers.CommandInvoker.scanner;

/**
 * 
 */
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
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


        try {
            String filepath = System.getenv("VAR");
            commandInvoker.collectionManager.upload(filepath);
            while (true) {
                System.out.println("Введите команду: ");
                try {
                    String commandNameAndArgs = scanner.nextLine();
                    System.out.println(commandNameAndArgs);
                    String[] c = commandNameAndArgs.trim().split("\\s+");
                    commandInvoker.execute(c);
                } catch (NullPointerException e) {
                    System.out.println("Некорректный ввод команды. Попробуйте еще раз: ");
                }
            }
        } catch (NoSuchElementException e) {
            System.out.println("Завершение работы");
        }catch (NullPointerException e){
            System.out.println("Ошибка в файле " + e.getMessage());
        }
    }
}