package ListOfCommands;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

import static ListOfCommands.Add.scriptMode;
import static Managers.CommandInvoker.commandInvoker;


public class ExecuteScript implements Command {
    private static final Set<String> paths = new HashSet<>();
    String information = "execute_script file_name : считать и исполнить скрипт из указанного файла. В скрипте содержатся команды в таком же виде, в котором их вводит пользователь в интерактивном режиме.";
    @Override
    public void execute(String... args) {
        if (args.length != 1) {
            System.out.println("Неверное количество аргументов");
            return;
        }
        String fileName = args[0];
        File file = new File(fileName);

        if (!file.exists()) {
            System.out.println("Ошибка: файл не найден " + fileName);
            return;
        }
        String fullPath = file.getAbsolutePath();
        if (paths.contains(fullPath)) {
            System.out.println("Ошибка: рекурсия в скрипте " + fileName);
            return;
        }

        try (var reader = new BufferedReader(new FileReader(file))) {
            paths.add(fullPath);
            scriptMode = true;
            String line;
            while (true) {
                line = reader.readLine();
                if (line == null) {
                    break;
                }
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                commandInvoker.execute(line.split(" "));
            }

            System.out.println("Скрипт " + fileName + " выполнен");


        } catch (IOException e) {
            System.out.println("Ошибка: недостаточно прав");
        } finally {
            paths.remove(fullPath);
            scriptMode = false;
        }
    }

    @Override
    public String getName() {
        return "execute_script";
    }

    @Override
    public String getInf() {
        return information;
    }
}
