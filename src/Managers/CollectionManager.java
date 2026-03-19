package Managers;

import Classes.Flat;

import java.util.PriorityQueue;

public class CollectionManager {
    private PriorityQueue<Flat> collectionsFlat;

    public CollectionManager(){
        this.collectionsFlat = new PriorityQueue<Flat>();

    }
    public void addCollections( Flat element){
        collectionsFlat.add(element);
    }

    public PriorityQueue getCollectionFlat(){
        return collectionsFlat;
    }
}
