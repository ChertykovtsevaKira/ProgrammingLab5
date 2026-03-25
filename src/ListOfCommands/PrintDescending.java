package ListOfCommands;

import Classes.Flat;

import java.util.ArrayList;

import static Managers.CommandInvoker.collectionManager;

public class PrintDescending implements Command {
    String information = "print_descending : вывести элементы коллекции в порядке убывания";

    @Override
    public void execute(String... args) {
        if (collectionManager.getSizeCollection() > 0) {
            ArrayList<Flat> collection = new ArrayList<>();
            collection.addAll(collectionManager.getReverseSortedCollection());
            for (Flat el : collection) {
                System.out.println("id: " + el.getId() + " name:  " + el.getName() + " X: " + el.getCoordinates().getX() + " Y: " + el.getCoordinates().getY() + " Creation Date: " + el.getCreationDate() + " Area: " + el.getArea() + " Number of rooms: " + el.getNumberOfRooms());
            }

        } else {
            System.out.println("Коллекция пуста");
        }
    }

    @Override
    public String getName() {
        return "print_descending";
    }

    @Override
    public String getInf() {
        return information;
    }
}
