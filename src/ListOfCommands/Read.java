package ListOfCommands;
import java.io.*;

public class Read implements Command {
    String information = "Read: Считывает файл";

    @Override
    public void execute(String... args) {
        try {
            if (args.length != 1) {
                System.out.println("Неверное количество аргументов");
                return;
            }
            String filename = args[0].trim();
            // почитать (посмотреть исходный код) а что именно прошел ваш файлик, когда вы его конвертировали из одного reader-a в другой
            File myFile = new File(filename);
            if (myFile.length() == 0) {
                System.out.println("Файл пуст");
                return;
            }
            FileReader filereader = new FileReader(myFile);
            BufferedReader reader = new BufferedReader(filereader);
            String line = null;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            reader.close();

        } catch (IOException ex) {
            System.out.println("Ошибка чтения файла ");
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

