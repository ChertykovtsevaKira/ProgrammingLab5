package server.commands;

import packet.Request;
import packet.Response;
import packet.classes.Flat;
import packet.ManagerSetId;


import java.time.LocalDateTime;


import static server.managers.CommandInvoker.collectionManager;
import static server.managers.ServerLogger.logger;

public class Add implements Command {
    private final String info = "add {element} : добавить элемент";

    @Override
    public Response execute(Request request) {
        logger.info("Начало выполнения команды add");

        Object data = request.getData();
        String argument = request.getArgument();


        if (argument != null && argument.trim().startsWith("{")) {
            boolean success = collectionManager.addForExecute(argument);
            return success ?
                    new Response(200, "Элемент добавлен из JSON c id:", null) :
                    new Response(400, "Ошибка добавления элемента из JSON", null);
        }
        if (!(data instanceof Flat)) {
            return new Response(400, "Неверный формат данных", null);
        }
        Flat flat = (Flat) data;
        flat.setId(ManagerSetId.generateId());
        flat.setCreationDate(LocalDateTime.now());

        collectionManager.addCollections(flat);
        logger.info("Добавлен элемент с id={}", flat.getId());

        return new Response(200, "Элемент добавлен с id: " + flat.getId(), null);
    }


    @Override
    public String getName() {
        return "add";
    }

    @Override
    public String getInf() {
        return info;
    }
}