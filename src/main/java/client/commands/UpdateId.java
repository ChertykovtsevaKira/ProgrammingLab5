package client.commands;

import packet.Request;
import packet.Response;
import packet.classes.Flat;

import java.io.IOException;
import java.nio.channels.SocketChannel;

import static client.ClientMain.*;
import static client.Validation.checkValidation;

public class UpdateId implements Command {
    private final String info = "update_id id {element} : обновить элемент по id";

    @Override
    public void execute(SocketChannel channel, String... args) throws IOException {
        if (args.length != 1) {
            System.out.println("Неверное количество аргументов");
            return;
        }

        try {
            String id = args[0];
            sendRequest(new Request("update_id", id, null));
            Response checkResponse = receiveResponse();

            if (checkResponse == null) {
                System.out.println("Ошибка: сервер не ответил");
                return;
            }

            if (checkResponse.getStatus() != 200) {
                System.out.println(checkResponse.getMessage());
                return;
            }

            System.out.println("Введите новые данные элемента:");
            Flat flat = checkValidation();

            sendRequest(new Request("update_id", id, flat));
            Response updateResponse = receiveResponse();

            if (updateResponse != null) {
                System.out.println(updateResponse.getMessage());
            }
        } catch (Exception e) {
            System.err.println("Ошибка: " + e.getMessage());
            throw new IOException("Ошибка соединения", e);
        }
    }

    @Override
    public String getName() {
        return "update_id";
    }

    @Override
    public String getInf() {
        return info;
    }

}