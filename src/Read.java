import java.io.File;
import java.io.FileNotFoundException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.Scanner;

public class Read implements Command{
    @Override
    public void execute(String... args) {
        try {
            Scanner scanner = new Scanner(new File("src\\scratch_1.txt"));
            while (scanner.hasNextLine()){
                System.out.println(scanner.nextLine());
            }
            scanner.close();
        }
        catch (FileNotFoundException e){
            System.out.println("Файл не найден");
        }

    }

    @Override
    public String getName() {
        return "read";
    }
}
