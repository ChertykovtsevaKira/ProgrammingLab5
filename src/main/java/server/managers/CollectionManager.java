package server.managers;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import packet.ManagerSetId;
import packet.classes.*;
import org.slf4j.Logger;

import java.io.*;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;



import static packet.ManagerSetId.generateId;
import static server.managers.CommandInvoker.collectionManager;

public class CollectionManager {
    private static final Logger logger = ServerLogger.getLogger(CollectionManager.class);
    private PriorityQueue<Flat> collectionsFlat;
    LocalDateTime InitializationTime = LocalDateTime.now();


    public CollectionManager() {
        this.collectionsFlat = new PriorityQueue<Flat>(Comparator.comparing(Flat::getId));
        logger.info("CollectionManager инициализирован");
    }

    public void addCollections(Flat element) {
        collectionsFlat.add(element);
        logger.debug("Добавлен элемент с id={}", element.getId());
    }

    public PriorityQueue<Flat> getCollection() {
        return this.collectionsFlat;
    }

    public int getSizeCollection() {
        return this.collectionsFlat.size();
    }

    public void clearCollection() {
        logger.warn("Очистка коллекции! Было элементов: {}", collectionsFlat.size());
        collectionsFlat.clear();
    }

    public boolean removeById(Long id) {
        boolean removed = collectionsFlat.removeIf(flat -> (((Long) flat.getId()).equals(id)));
        if (removed) {
            logger.info("Удалён элемент с id={}", id);
        } else {
            logger.warn("Элемент с id={} не найден для удаления", id);
        }
        return removed;
    }

    public List<Flat> getSortedCollection() {
        return collectionsFlat.stream()
                .sorted()
                .collect(Collectors.toList());
    }

    public List<Flat> getReverseSortedCollection() {
        return collectionsFlat.stream()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());
    }

    public Flat removeHead() {
        Flat head = this.collectionsFlat.poll();
        if (head != null) {
            logger.info("Удалён первый элемент с id={}", head.getId());
        }
        return head;
    }

    public LocalDateTime getInitializationTime() {
        return this.InitializationTime;
    }

    public boolean addForExecute(String json) {
        logger.info("Попытка добавления элемента из JSON скрипта");

        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());

        try {
            Flat el = mapper.readValue(json, Flat.class);

            if (el == null) {
                logger.error("Не удалось распарсить JSON - получен null");
                return false;
            }

            if (el.getCoordinates() == null || el.getHouse() == null) {
                logger.error("Координаты или House не могут быть null");
                return false;
            }

            if (el.getName() == null || el.getName().isEmpty()) {
                logger.error("Name не может быть пустым");
                return false;
            }
            if (el.getCoordinates().getX() > 243) {
                logger.error("Координата X {} превышает максимум 243", el.getCoordinates().getX());
                return false;
            }
            if (el.getCoordinates().getY() <= -634) {
                logger.error("Координата Y {} меньше или равна -634", el.getCoordinates().getY());
                return false;
            }
            if (el.getArea() == null || el.getArea() <= 0 || el.getArea() > 845) {
                logger.error("Area {} вне диапазона (0, 845]", el.getArea());
                return false;
            }
            if (el.getNumberOfRooms() == null || el.getNumberOfRooms() <= 0) {
                logger.error("NumberOfRooms {} должен быть больше 0", el.getNumberOfRooms());
                return false;
            }
            if (el.getFurniture() == null) {
                logger.error("Furniture не может быть null");
                return false;
            }
            if (el.getFurnish() == null) {
                logger.error("Furnish не может быть null");
                return false;
            }
            if (el.getTransport() == null) {
                logger.error("Transport не может быть null");
                return false;
            }
            if (el.getHouse().getName() == null || el.getHouse().getName().isEmpty()) {
                logger.error("House name не может быть пустым");
                return false;
            }
            if (el.getHouse().getYear() == null || el.getHouse().getYear() <= 0) {
                logger.error("House year {} должен быть больше 0", el.getHouse().getYear());
                return false;
            }
            if (el.getHouse().getNumberOfLifts() == null || el.getHouse().getNumberOfLifts() <= 0) {
                logger.error("House numberOfLifts {} должен быть больше 0", el.getHouse().getNumberOfLifts());
                return false;
            }

            Coordinates coordinates = new Coordinates(el.getCoordinates().getX(), el.getCoordinates().getY());
            House house = new House(el.getHouse().getName(), el.getHouse().getYear(), el.getHouse().getNumberOfLifts());
            Flat newFlat = new Flat(
                    el.getName(),
                    coordinates,
                    el.getArea(),
                    el.getNumberOfRooms(),
                    el.getFurniture(),
                    el.getFurnish(),
                    el.getTransport(),
                    house
            );

            //long newId = ManagerSetId.generateId();
//            newFlat.setId(newId);
//            newFlat.setCreationDate(LocalDateTime.now());

            collectionsFlat.add(newFlat);
            logger.info("Элемент из скрипта добавлен в коллекцию с id: {}", newFlat.getId());

            return true;

        } catch (JsonProcessingException e) {
            logger.error("Ошибка парсинга JSON: {}", e.getMessage(), e);
            return false;
        } catch (Exception e) {
            logger.error("Ошибка при добавлении элемента: {}", e.getMessage(), e);
            return false;
        }
    }

    public boolean updateIdForExecute(String json) {
        logger.info("Попытка обновления элемента из JSON скрипта");

        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());

        try {
            Flat newEl = mapper.readValue(json, Flat.class);

            if (newEl == null) {
                logger.error("Не удалось распарсить JSON - получен null");
                return false;
            }

            if (newEl.getId() == null) {
                logger.error("ID элемента не может быть null");
                return false;
            }

            Optional<Flat> optionalFlat = collectionsFlat.stream()
                    .filter(flat -> flat.getId().equals(newEl.getId()))
                    .findFirst();

            if (optionalFlat.isEmpty()) {
                logger.warn("Элемент с id {} не найден для обновления", newEl.getId());
                return false;
            }

            Flat existingFlat = optionalFlat.get();
            if (newEl.getCoordinates() == null || newEl.getHouse() == null) {
                logger.error("Координаты или House не могут быть null");
                return false;
            }

            if (newEl.getName() == null || newEl.getName().isEmpty()) {
                logger.error("Name не может быть пустым");
                return false;
            }
            if (newEl.getCoordinates().getX() > 243) {
                logger.error("Координата X {} превышает максимум 243", newEl.getCoordinates().getX());
                return false;
            }
            if (newEl.getCoordinates().getY() <= -634) {
                logger.error("Координата Y {} меньше или равна -634", newEl.getCoordinates().getY());
                return false;
            }
            if (newEl.getArea() == null || newEl.getArea() <= 0 || newEl.getArea() > 845) {
                logger.error("Area {} вне диапазона (0, 845]", newEl.getArea());
                return false;
            }
            if (newEl.getNumberOfRooms() == null || newEl.getNumberOfRooms() <= 0) {
                logger.error("NumberOfRooms {} должен быть больше 0", newEl.getNumberOfRooms());
                return false;
            }
            if (newEl.getFurniture() == null) {
                logger.error("Furniture не может быть null");
                return false;
            }
            if (newEl.getFurnish() == null) {
                logger.error("Furnish не может быть null");
                return false;
            }
            if (newEl.getTransport() == null) {
                logger.error("Transport не может быть null");
                return false;
            }
            if (newEl.getHouse().getName() == null || newEl.getHouse().getName().isEmpty()) {
                logger.error("House name не может быть пустым");
                return false;
            }
            if (newEl.getHouse().getYear() == null || newEl.getHouse().getYear() <= 0) {
                logger.error("House year {} должен быть больше 0", newEl.getHouse().getYear());
                return false;
            }
            if (newEl.getHouse().getNumberOfLifts() == null || newEl.getHouse().getNumberOfLifts() <= 0) {
                logger.error("House numberOfLifts {} должен быть больше 0", newEl.getHouse().getNumberOfLifts());
                return false;
            }
            existingFlat.setName(newEl.getName());
            existingFlat.setCoordinates(newEl.getCoordinates());
            existingFlat.setArea(newEl.getArea());
            existingFlat.setNumberOfRooms(newEl.getNumberOfRooms());
            existingFlat.setFurniture(newEl.getFurniture());
            existingFlat.setFurnish(newEl.getFurnish());
            existingFlat.setTransport(newEl.getTransport());
            existingFlat.setHouse(newEl.getHouse());

            logger.info("Элемент с id: {} обновлён из скрипта", existingFlat.getId());

            return true;

        } catch (JsonProcessingException e) {
            logger.error("Ошибка парсинга JSON: {}", e.getMessage(), e);
            return false;
        } catch (Exception e) {
            logger.error("Неожиданная ошибка при обновлении из JSON: {}", e.getMessage(), e);
            return false;
        }
    }

    public void upload(String filename) {
        logger.info("Загрузка коллекции из файла: {}", filename);

        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        File myfile = new File(filename);
        String line;
        try (var reader = new BufferedReader(new FileReader(myfile))) {
            while ((line = reader.readLine()) != null) {
                Flat[] collection = mapper.readValue(line, Flat[].class);
                for (Flat el : collection) {
                    this.collectionsFlat.add(el);
                }
                ManagerSetId.updateMaxId(this.collectionsFlat);
            }
        } catch (FileNotFoundException e) {
            logger.error("Файл не найден: {}", e.getMessage());
        } catch (IOException e) {
            logger.error("Ошибка чтения файла: {}", e.getMessage(), e);
        }
        if (collectionManager.getSizeCollection() == 0) {
            logger.warn("Коллекция пуста");
        } else {
            logger.info("В коллекции {} элементов", collectionManager.getSizeCollection());
        }
    }

    public void setCollection(PriorityQueue<Flat> collection) {
        if (collection != null) {
            this.collectionsFlat = collection;
            generateId();
            logger.info("Коллекция установлена, элементов: {}", collection.size());
        }
    }

    public String getInfo() {
        return "Тип коллекции: PriorityQueue\n" +
                "Дата инициализации: " + this.InitializationTime + "\n" +
                "Количество элементов: " + collectionsFlat.size();
    }

    public String getSortedCollectionFlat() {
        return collectionsFlat.stream()
                .sorted()
                .map(this::formatFlatToString)
                .collect(Collectors.joining("\n"));
    }

    public String getReversedCollectionFlat() {
        return collectionsFlat.stream()
                .sorted(Comparator.reverseOrder())
                .map(this::formatFlatToString)
                .collect(Collectors.joining("\n"));
    }

    public String formatFlatToString(Flat flat) {
        return String.format(
                "id: %d, name: %s, coordinates: {x: %.2f, y: %.2f}, " +
                        "creationDate: %s, area: %.2f, numberOfRooms: %d, " +
                        "furniture: %s, furnish: %s, transport: %s, " +
                        "house: {name: %s, year: %d, numberOfLifts: %d}",
                flat.getId(),
                flat.getName(),
                flat.getCoordinates().getX(),
                flat.getCoordinates().getY(),
                flat.getCreationDate(),
                flat.getArea(),
                flat.getNumberOfRooms(),
                flat.getFurniture(),
                flat.getFurnish(),
                flat.getTransport() != null ? flat.getTransport() : "null",
                flat.getHouse() != null ? flat.getHouse().getName() : "null",
                flat.getHouse() != null ? flat.getHouse().getYear() : 0,
                flat.getHouse() != null ? flat.getHouse().getNumberOfLifts() : 0
        );
    }
}