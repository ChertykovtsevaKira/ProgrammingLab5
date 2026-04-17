package Managers;

import Classes.*;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.*;
import java.time.LocalDateTime;
import java.util.*;

import static Managers.CommandInvoker.collectionManager;

/**
 *
 */
public class CollectionManager {
    private PriorityQueue<Flat> collectionsFlat;
    LocalDateTime InitializationTime = LocalDateTime.now();

    public CollectionManager() {
        this.collectionsFlat = new PriorityQueue<Flat>(Comparator.comparing(Flat::getId));

    }

    public void addCollections(Flat element) {
        collectionsFlat.add(element);
    }

    public PriorityQueue<Flat> getCollectionFlat() {
        return this.collectionsFlat;
    }

    public int getSizeCollection() {
        return this.collectionsFlat.size();
    }

    public void clearCollection() {
        collectionsFlat.clear();
    }

    public boolean removeById(Long id) {
        return collectionsFlat.removeIf(flat -> (((Long) flat.getId()).equals(id)));
    }

    public List<Flat> getSortedCollection() {
        List<Flat> sortedCollection = new ArrayList<>(collectionsFlat);
        sortedCollection.sort(Comparator.naturalOrder());
        return sortedCollection;
    }

    public List<Flat> getReverseSortedCollection() {
        List<Flat> sortedCollection = new ArrayList<>(collectionsFlat);
        sortedCollection.sort(Comparator.reverseOrder());
        return sortedCollection;
    }

    public Flat removeHead() {
        return this.collectionsFlat.poll();
    }

    public LocalDateTime getInitializationTime() {
        return this.InitializationTime;
    }

    public void UpdateCollection(Long id) {
        Flat oldFlat = null;
        LocalDateTime time = null;
        for (Flat flat : this.collectionsFlat) {
            if (flat.getId().equals(id)) {
                time = flat.getCreationDate();
                oldFlat = flat;
                break;
            }
        }
        if (oldFlat == null) {
            System.out.println("Элемент с id: " + id + " не найден");
            return;
        }
        System.out.println("Введите новые значения для элемента: ");
        String name = Validation.getName();
        Float X = Validation.getCoordinateX();
        Float Y = Validation.getCoordinateY();
        Coordinates coordinates = new Coordinates(X, Y);
        Float area = Validation.getArea();
        Long numberOfRooms = Validation.getNumberOfRooms();
        Boolean furniture = Validation.getFurniture();
        Furnish furnish = Validation.getFurnish();
        Transport transport = Validation.getTransport();
        String houseName = Validation.getHousename();
        Long houseYear = Validation.getHouseYear();
        Long NumberOfLifts = Validation.getHouseYnumberOfLifts();
        House house = new House(houseName, houseYear, NumberOfLifts);
        oldFlat.setId(id);
        oldFlat.setName(name);
        oldFlat.setCoordinates(coordinates);
        oldFlat.setCreationDate(time);
        oldFlat.setArea(area);
        oldFlat.setNumberOfRooms(numberOfRooms);
        oldFlat.setFurniture(furniture);
        oldFlat.setFurnish(furnish);
        oldFlat.setTransport(transport);
        oldFlat.setHouse(house);
        System.out.println("Элемент обновлен с id: " + oldFlat.getId());

    }

    public void addForExecute(String json) {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        try {
            Flat el = mapper.readValue(json, Flat.class);
            if (el == null) {
                System.out.println("Ошибка, не удалось распарсить json");
                return;
            }
            if (el.getName() != null && el.getCoordinates().getX() <= 243 && el.getCoordinates().getY() > -634 && el.getCoordinates() != null && el.getArea() > 0 && el.getArea() <= 845 && el.getNumberOfRooms() > 0 && el.getFurniture() != null && el.getFurnish() != null && el.getTransport() != null && el.getHouse().getName() != null && el.getHouse().getYear() > 0 && el.getHouse().getNumberOfLifts() > 0 && el.getHouse() != null) {
                Coordinates coordinates = new Coordinates(el.getCoordinates().getX(), el.getCoordinates().getY());
                Flat newFlat = new Flat(el.getName(), coordinates, el.getArea(), el.getNumberOfRooms(), el.getFurniture(), el.getFurnish(), el.getTransport(), el.getHouse());
                collectionsFlat.add(newFlat);
                System.out.println("Элемент из скрипта добавлен в коллекцию c id:" + newFlat.getId());
            } else {
                System.out.println("Вы пытаетесь ввести невалидные значения для элемента с id: " + el.getId());
            }

        } catch (JsonProcessingException e) {
            System.out.println("Ошибка парсинга json, введите корректные значения: " + e.getMessage());
        }
    }

    public void updateIdForExecute(String json) {
        boolean elementIsFound = false;
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        try {
            Flat newEl = mapper.readValue(json, Flat.class);
            if (newEl == null) {
                System.out.println("Ошибка, не удалось распарсить json");
                return;
            }
            for (Flat newFlat : collectionManager.getCollectionFlat()) {
                if (newEl.getId().equals(newFlat.getId())) {
                    elementIsFound = true;
                    if (newEl.getName() != null && newEl.getCoordinates() != null && newEl.getCoordinates().getX() <= 243 && newEl.getCoordinates().getY() > -634 && newEl.getArea() > 0 && newEl.getArea() <= 845 && newEl.getNumberOfRooms() > 0 && newEl.getFurniture() != null && newEl.getFurnish() != null && newEl.getTransport() != null && newEl.getHouse() != null && newEl.getHouse().getName() != null && newEl.getHouse().getYear() > 0 && newEl.getHouse().getNumberOfLifts() > 0) {
                        newFlat.setId(newFlat.getId());
                        newFlat.setName(newEl.getName());
                        newFlat.setCoordinates(newEl.getCoordinates());
                        newFlat.setCreationDate(newFlat.getCreationDate());
                        newFlat.setArea(newEl.getArea());
                        newFlat.setNumberOfRooms(newEl.getNumberOfRooms());
                        newFlat.setFurniture(newEl.getFurniture());
                        newFlat.setFurnish(newEl.getFurnish());
                        newFlat.setTransport(newEl.getTransport());
                        newFlat.setHouse(newEl.getHouse());
                        System.out.println("Элемент с id: " + newFlat.getId() + " обновлен, name:" + newFlat.getName());
                        break;
                    } else {
                        System.out.println("Вы пытаетесь ввести невалидные значения для элемента с id: " + newFlat.getId());
                    }
                }
            }
            if (!elementIsFound) {
                System.out.println("Элемент с id: " + newEl.getId() + " не найден ");
            }
        } catch (JsonProcessingException e) {
            System.out.println("Ошибка парсинга json, введите корректные значения: " + e.getMessage());
        }

    }

    public void showCollection() {
        ArrayList<Flat> collection = new ArrayList<>();
        collection.addAll(collectionManager.getSortedCollection());
        for (Flat el : collection) {
            System.out.println("id: " + el.getId() + " name:  " + el.getName() + " X: " + el.getCoordinates().getX() + " Y: " + el.getCoordinates().getY() + " Creation Date: " + el.getCreationDate() + " Area: " + el.getArea() + " Number of rooms: " + el.getNumberOfRooms() + " Furniture: " + el.getFurniture() + " Furnish: " + el.getFurnish() + " Transport: " + el.getTransport() + " House: " + " name: " + el.getHouse().getName() + " year: " + el.getHouse().getYear() + " numberOfLifts: " + el.getHouse().getNumberOfLifts());
        }
    }

    public void showDescendingCollection() {
        ArrayList<Flat> collection = new ArrayList<>();
        collection.addAll(collectionManager.getReverseSortedCollection());
        for (Flat el : collection) {
            System.out.println("id: " + el.getId() + " name:  " + el.getName() + " X: " + el.getCoordinates().getX() + " Y: " + el.getCoordinates().getY() + " Creation Date: " + el.getCreationDate() + " Area: " + el.getArea() + " Number of rooms: " + el.getNumberOfRooms() + " Furniture: " + el.getFurniture() + " Furnish: " + el.getFurnish() + " Transport: " + el.getTransport() + " House: " + " name: " + el.getHouse().getName() + " year: " + el.getHouse().getYear() + " numberOfLifts: " + el.getHouse().getNumberOfLifts());

        }
    }

    public void filterContainsName(String name) {
        ArrayList<Flat> collectionNames = new ArrayList<>();
        for (Flat el : collectionManager.getCollectionFlat()) {
            if (el.getName().contains(name)) {
                collectionNames.add(el);
            }
        }
        if (!collectionNames.isEmpty()) {
            for (Flat el : collectionNames) {
                System.out.println("id: " + el.getId() + " name:  " + el.getName() + " X: " + el.getCoordinates().getX() + " Y: " + el.getCoordinates().getY() + " Creation Date: " + el.getCreationDate() + " Area: " + el.getArea() + " Number of rooms: " + el.getNumberOfRooms() + " Furniture: " + el.getFurniture() + " Furnish: " + el.getFurnish() + " Transport: " + el.getTransport() + " House: " + " name: " + el.getHouse().getName() + " year: " + el.getHouse().getYear() + " numberOfLifts: " + el.getHouse().getNumberOfLifts());
            }
        } else {
            System.out.println("В коллекции нет элемента с таким именем");
        }
    }

    public void upload(String filename) {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        File myfile = new File(filename);
        String line;
        try (var reader = new BufferedReader(new FileReader(myfile))) {
            while ((line = reader.readLine())!= null) {
                Flat[] collection = mapper.readValue(line, Flat[].class);
                for(Flat el: collection){
                    this.collectionsFlat.add(el);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден" + e.getMessage());
        } catch (IOException e) {
            System.out.println("Ошибка чтения файла" + e.getMessage());
        }if (collectionManager.getSizeCollection() == 0) {
            System.out.println("Коллекция пуста");
        }else{
            System.out.println("В коллекции " + collectionManager.getSizeCollection() + " элементов");
        }
    }
}




