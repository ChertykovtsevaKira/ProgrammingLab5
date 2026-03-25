package Managers;

import Classes.*;

import java.time.LocalDateTime;
import java.util.*;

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
         final Long newId = null;
        for (Flat flat : this.collectionsFlat) {
            if (flat.getId().equals(id)) {
                time = flat.getCreationDate();
                oldFlat = flat;
                break;
            }
        }
        if (oldFlat == null) {
            System.out.println("Элемент с id " + id + " не найден");
            return;
        }
        System.out.println("Введите новые значения для элемента");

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
        Flat newFlat = new Flat(oldFlat.getId(), name, coordinates, time, area, numberOfRooms, furniture, furnish, transport, house);
        removeById(id);
        collectionsFlat.add(newFlat);
        System.out.println("Элемент обновлен");

    }

}
