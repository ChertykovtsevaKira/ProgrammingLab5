package ListOfCommands;

import Classes.Flat;

import java.util.ArrayList;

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
        collectionManager.filterContainsName(name);
//        ArrayList<Flat> collectionNames = new ArrayList<>();
//
//        for (Flat el: collectionManager.getCollectionFlat()){
//            if(el.getName().contains(name)){
//                collectionNames.add(el);
//            }else {System.out.println(  "Нет элементов, значение поля name которых содержит заданную подстроку ");
//            return;}
//        }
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
