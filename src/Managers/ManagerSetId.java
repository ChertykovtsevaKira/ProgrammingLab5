package Managers;

public class ManagerSetId {
    private static long id = 0;
    public static long generateId(){
        return id++;
    }
    public static void setId(long maxId){
        id = maxId++;
    }
}
