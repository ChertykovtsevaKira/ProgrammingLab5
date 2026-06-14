package server.commands;

import packet.Request;
import packet.Response;
import packet.classes.Flat;


import java.io.IOException;
import java.nio.channels.SocketChannel;
import java.util.PriorityQueue;
import java.util.stream.Collectors;

import static server.managers.CommandInvoker.collectionManager;
import static server.managers.ServerLogger.logger;

public class UpdateId implements Command {
    private final String info = "update_id id {element} : обновить значение элемента коллекции, id которого равен заданному";

    @Override
    public Response execute(Request request) {
        logger.info("Начало выполнения команды update_id");

        String arg = request.getArgument();
        Object data = request.getData();

        if (arg == null || arg.isEmpty()) {
            logger.warn("Команда update_id вызвана без аргумента id");
            return new Response(400, "Не указан аргумент id", null);
        }
        if (arg != null && arg.startsWith("{")) {
            logger.info("Получены JSON данные для update_id");
            boolean success = collectionManager.updateIdForExecute(arg);
            if (success) {
                return new Response(200, "Элемент обновлён из JSON", null);
            } else {
                return new Response(400, "Ошибка обновления элемента из JSON", null);
            }
        }

        try {
            long id = Long.parseLong(arg);

            if (!(data instanceof Flat)) {
                logger.info("Проверка существования элемента с id={}", id);

                Flat existingFlat = collectionManager.getCollection().stream()
                        .filter(flat -> flat.getId().equals(id))
                        .findFirst()
                        .orElse(null);

                if (existingFlat != null) {
                    logger.info("Элемент с id={} найден", id);
                    return new Response(200, "Элемент с id " + id + " найден", existingFlat);
                } else {
                    logger.warn("Элемент с id={} не найден", id);
                    return new Response(400, "Элемент с id " + id + " не найден", null);
                }
            }
            Flat newFlat = (Flat) data;
            logger.info("Обновление элемента с id={}", id);

            boolean exists = collectionManager.getCollection().stream()
                    .anyMatch(flat -> flat.getId().equals(id));

            if (!exists) {
                logger.warn("Элемент с id={} не найден для обновления", id);
                return new Response(400, "Элемент с id " + id + " не найден", null);
            }

            PriorityQueue<Flat> updatedCollection = collectionManager.getCollection().stream()
                    .map(flat -> {
                        if (flat.getId().equals(id)) {
                            return new Flat(
                                    id,
                                    newFlat.getName(),
                                    newFlat.getCoordinates(),
                                    flat.getCreationDate(),
                                    newFlat.getArea(),
                                    newFlat.getNumberOfRooms(),
                                    newFlat.getFurniture(),
                                    newFlat.getFurnish(),
                                    newFlat.getTransport(),
                                    newFlat.getHouse()
                            );
                        }
                        return flat;
                    })
                    .collect(Collectors.toCollection(
                            () -> new PriorityQueue<>(java.util.Comparator.comparing(Flat::getId))
                    ));


            collectionManager.clearCollection();
            updatedCollection.forEach(collectionManager::addCollections);

            logger.info("Элемент с id={} успешно обновлен", id);
            return new Response(200, "Элемент с id " + id + " обновлен", null);

        } catch (NumberFormatException e) {
            logger.error("Неверный формат id: {}", arg);
            return new Response(400, "Неверный формат id", null);
        } catch (Exception e) {
            logger.error("Ошибка в update_id: {}", e.getMessage());
            return new Response(500, "Ошибка: " + e.getMessage(), null);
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