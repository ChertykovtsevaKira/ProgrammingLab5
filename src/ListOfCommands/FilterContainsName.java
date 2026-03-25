package ListOfCommands;

import Classes.Flat;

import static Managers.CommandInvoker.collectionManager;

public class FilterContainsName implements Command {

    String information = "filter_contains_name name : вывести элементы, значение поля name которых содержит заданную подстроку";

    @Override
    public void execute(String... args) {
        if (args.length != 1) {
            System.out.println("Неверное количество аргументов");
            return;
        }
        String name = args[0].trim();

        for (Flat el: collectionManager.getCollectionFlat()){
            if(el.getName().contains(name)){
                System.out.println("id: " + el.getId() + " name:  " + el.getName() + " X: " + el.getCoordinates().getX() + " Y: " + el.getCoordinates().getY() + " Creation Date: " + el.getCreationDate() + " Area: " + el.getArea() + " Number of rooms: " + el.getNumberOfRooms() + " Furniture: " + el.getFurniture() + " Furnish: " + el.getFurnish() + " Transport: " + el.getTransport() + " House: " + " name: "+ el.getHouse().getHouseName() + " year: " + el.getHouse().getHouseYear() + " numberOfLifts: " +  el.getHouse().getNumberOfLifts());
                return;
            }else {System.out.println(  "Нет элементов, значение поля name которых содержит заданную подстроку ");}
        }
    }

    @Override
    public String getName() {
        return "filter_contains_name";
    }

    @Override
    public String getInf() {
        return information;
    }
}
