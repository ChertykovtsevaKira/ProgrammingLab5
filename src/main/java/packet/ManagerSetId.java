package packet;

import packet.classes.Flat;
import java.util.PriorityQueue;

public class ManagerSetId {
    private static long maxId = 1;

    public static long generateId() {
        return ++maxId;
    }

    public static void updateMaxId(PriorityQueue<Flat> collection) {
        if (collection != null && !collection.isEmpty()) {
            for (Flat el : collection) {
                if (el.getId() != null && el.getId() > maxId) {
                    maxId = el.getId();
                }
            }
        }
    }

    public static void setId(Long newId) {
        if (newId != null && newId > maxId) {
            maxId = newId;
        }
    }
}