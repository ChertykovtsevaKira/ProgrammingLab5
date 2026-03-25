package Managers;

import Classes.Flat;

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

    public void UpdateCollection() {

    }

}
