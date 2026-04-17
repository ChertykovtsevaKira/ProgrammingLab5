package Managers;

import Classes.Flat;

import java.util.ArrayList;

import static Managers.CommandInvoker.collectionManager;

public class ManagerSetId {
    private static long id = 1;
    public static long generateId() {
        ArrayList<Flat> collection = new ArrayList<>();
        long maxId = 0;
        if (collectionManager.getSizeCollection() != 0) {
            collection.addAll(collectionManager.getSortedCollection());
            for (Flat el : collection) {
                if (el.getId() > maxId) {
                    maxId = el.getId();
                }
            }
            return maxId + 1;
        } else {
            return id;
        }

    }

    public static void setId(Long newId) {
        id = newId;
    }
}
