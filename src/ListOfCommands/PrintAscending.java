package ListOfCommands;

import Classes.Flat;

import java.util.ArrayList;

import static Managers.CommandInvoker.collectionManager;

public class PrintAscending implements Command {
    String information = "print_ascending : вывести элементы коллекции в порядке возрастания";

    @Override
    public void execute(String... args) {
        if (collectionManager.getSizeCollection() > 0) {
            ArrayList<Flat> collection = new ArrayList<>();
            collection.addAll(collectionManager.getSortedCollection());
            for (Flat el : collection) {
                System.out.println("id: " + el.getId() + " name:  " + el.getName() + " X: " + el.getCoordinates().getX() + " Y: " + el.getCoordinates().getY() + " Creation Date: " + el.getCreationDate() + " Area: " + el.getArea() + " Number of rooms: " + el.getNumberOfRooms());
            }

        } else {
            System.out.println("Коллекция пуста");
        }
    }

    @Override
    public String getName() {
        return "print_ascending";
    }

    @Override
    public String getInf() {
        return information;
    }

}
