import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);



    CommandInvoker commandInvoker = new CommandInvoker();
    commandInvoker.registerCommand(new Info());
    commandInvoker.registerCommand(new Read());

        while (true){
        String commandName = scanner.nextLine();
        System.out.println(commandName);
        commandInvoker.execute(commandName);

        }
    }
}