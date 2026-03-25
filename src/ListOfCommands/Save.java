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
    String information = "save : сохранить коллекцию в файл";

    @Override
    public void execute(String... args) {
        if (args.length != 1) {
            System.out.println("Неверное количество аргументов");
            return;
        }
        String path = args[0].trim();
        File file = new File(path);
        if(!path.endsWith(".json")){
            System.out.println("Ошибка: файл должен быть с расширением .json");
            return;
        }
        try {
            ObjectMapper mapper = new ObjectMapper();
            mapper.registerModule(new JavaTimeModule());
            mapper.enable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
            mapper.enable(SerializationFeature.INDENT_OUTPUT);
            String json = mapper.writeValueAsString(collectionManager);
            PrintWriter writer = new PrintWriter(file);
            writer.print(json);
            writer.close();
            System.out.println("Коллекция сохранена");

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
