package ListOfCommands;

import java.io.*;
import java.util.Scanner;

public class Read implements Command {
    String information = "Read: Считывает файл";


    @Override
    public void execute(String... args) {
        BufferedReader reader = null;
        try {
            String filename = args[0].trim();
            // почитать (посмотреть исходный код) а что именно прошел ваш файлик, когда вы его конвертировали из одного reader-a в другой
            File myFile = new File(filename);
            if (myFile.length() == 0) {
                System.out.println("Файл пуст");
            }
            FileReader filereader = new FileReader(myFile);
            // зачем ???
            reader = new BufferedReader(filereader);
            String line = null;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            reader.close();

        } catch (IOException ex) {
            System.out.println("Файл не найден, повторите попытку ");
        }

    }

    @Override
    public String getName() {
        return "read";
    }

    @Override
    public String getInf() {
        return information;
    }
}

