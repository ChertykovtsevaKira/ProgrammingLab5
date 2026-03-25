package ListOfCommands;

import Classes.Flat;

import java.util.ArrayList;

import static Managers.CommandInvoker.collectionManager;

public class Show implements Command {
    String information = "show : вывести в стандартный поток вывода все элементы коллекции в строковом представлении";

    @Override
    public void execute(String... args) {
        if (collectionManager.getSizeCollection() > 0) {
            ArrayList<Flat> collection = new ArrayList<>();
            collection.addAll(collectionManager.getCollectionFlat());
            for (Flat el : collection) {
                System.out.println("id: " + el.getId() + " name:  " + el.getName() + " X: " + el.getCoordinates().getX() + " Y: " + el.getCoordinates().getY() + " Creation Date: " + el.getCreationDate() + " Area: " + el.getArea() + " Number of rooms: " + el.getNumberOfRooms() + " Furniture: " + el.getFurniture() + " Furnish: " + el.getFurnish() + " Transport: " + el.getTransport() + " House: " + " name: "+ el.getHouse().getHouseName() + " year: " + el.getHouse().getHouseYear() + " numberOfLifts: " +  el.getHouse().getNumberOfLifts());
            }

        } else {
            System.out.println("Коллекция пуста");
        }

    }


    @Override
    public String getName() {
        return "show";
    }

    @Override
    public String getInf() {
        return information;
    }
}
