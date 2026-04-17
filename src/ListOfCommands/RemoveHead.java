package ListOfCommands;

import Classes.Flat;

import static Managers.CommandInvoker.collectionManager;

public class RemoveHead implements Command {
    String information = "remove_head : вывести первый элемент коллекции и удалить его";

    @Override
    public void execute(String... args) {
        if (collectionManager.getSizeCollection() > 0) {
            Flat el = collectionManager.removeHead();
            System.out.println("Элемент:  " + "id: " + el.getId() + " name:  " + el.getName() + " X: " + el.getCoordinates().getX() + " Y: " + el.getCoordinates().getY() + " Creation Date: " + el.getCreationDate() + " Area: " + el.getArea() + " Number of rooms: " + el.getNumberOfRooms() + " Furniture: " + el.getFurniture() + " Furnish: " + el.getFurnish() + " Transport: " + el.getTransport() + " House: " + " name: " + el.getHouse().getName() + " year: " + el.getHouse().getYear() + " numberOfLifts: " + el.getHouse().getNumberOfLifts() + " удален");
        } else {
            System.out.println("Коллекция пуста");
        }
    }

    @Override
    public String getName() {
        return "remove_head";
    }

    @Override
    public String getInf() {
        return information;
    }
}
