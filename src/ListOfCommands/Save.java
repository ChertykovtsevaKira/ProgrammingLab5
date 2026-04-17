package ListOfCommands;

import Classes.Flat;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;

import static Managers.CommandInvoker.collectionManager;

public class Save implements Command {
    String information = "save : сохранить коллекцию в файл(из переменной окружения)";

    @Override
    public void execute(String... args) {
        String filename = System.getenv("VAR");
        if (filename == null) {
            System.out.println("Переменная окружения пуста");
            return;
        }
        File file = new File(filename);
        try {
            ObjectMapper mapper = new ObjectMapper();
            mapper.registerModule(new JavaTimeModule());
            mapper.enable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
            //mapper.enable(SerializationFeature.INDENT_OUTPUT);
            String json = mapper.writeValueAsString(collectionManager.getCollectionFlat());
            PrintWriter writer = new PrintWriter(file);
            writer.print(json);
            writer.close();
            System.out.println("Коллекция сохранена в файл: " + filename);

        } catch (JsonProcessingException e) {
            System.out.println("Ошибка парсинга");
        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден");
        }
    }

    @Override
    public String getName() {
        return "save";
    }

    @Override
    public String getInf() {
        return information;
    }
}
