package Managers;

public class ManagerSetId {
    private static long id = 1;

    public static long generateId() {
        return id++;
    }

    public static void setId(Long newId) {
        id = newId;
    }
}
