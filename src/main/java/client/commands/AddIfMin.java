package client.commands;

import packet.Request;
import packet.Response;
import packet.classes.Flat;

import java.io.IOException;
import java.nio.channels.SocketChannel;

import static client.ClientMain.*;
import static client.Validation.checkValidation;

public class AddIfMin implements Command {
    private final String info = "addIfMin {element} : добавить новый элемент в коллекцию, если его значение меньше, чем у наименьшего элемента этой коллекции";

    @Override
    public void execute(SocketChannel channel, String... args) throws IOException {
        try {
            System.out.println("Введите данные элемента:");
            Flat flat = checkValidation();

            System.out.println("Отправка запроса на сервер...");
            sendRequest(new Request("addIfmin", flat));

            System.out.println("Ожидание ответа...");
            Response response = receiveResponse();

            if (response != null) {
                System.out.println(response.getMessage());
            } else {
                System.out.println("Ошибка: не получен ответ от сервера");
            }
        } catch (Exception e) {
            System.err.println("Ошибка при добавлении: " + e.getMessage());
            e.printStackTrace();
            throw new IOException("Ошибка соединения", e);
        }
    }

    @Override
    public String getName() {
        return "addIfMin";
    }

    @Override
    public String getInf() {
        return info;
    }


}