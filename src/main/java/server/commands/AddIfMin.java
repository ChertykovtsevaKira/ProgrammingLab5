package server.commands;

import packet.Request;
import packet.Response;
import packet.classes.Flat;

import java.util.ArrayList;

import static server.managers.CommandInvoker.collectionManager;


public class AddIfMin implements Command {
    private final String info = "addIfMin {element} : добавить новый элемент в коллекцию, если его значение меньше, чем у наименьшего элемента этой коллекции";


    @Override
    public Response execute(Request request) {
        ArrayList<Flat> collection = new ArrayList<>();
        collection.addAll(collectionManager.getCollection());
        try {
            Object data = request.getData();
            System.out.println("Получены данные типа: " + (data != null ? data.getClass().getName() : "null"));

            if (data instanceof Flat) {
                Flat flat = (Flat) data;
                for (Flat el : collection) {
                    if (flat.compareTo(el) < 0) {
                        collectionManager.addCollections(flat);
                        System.out.println("Элемент добавлен в коллекцию, id: " + flat.getId());
                    } else {
                        System.out.println("id текущего элемента больше id минимального элемента в коллекции");
                    }
                }
            } else {
                System.err.println("Ошибка: ожидаемый тип Flat, получено: " +
                        (data != null ? data.getClass().getName() : "null"));
                return new Response(400, "Ошибка: неверный тип данных", null);
            }
        } catch (Exception e) {
            System.err.println("Ошибка при добавлении: " + e.getMessage());
            e.printStackTrace();
            return new Response(500, "Ошибка сервера: " + e.getMessage(), null);
        }
        return null;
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