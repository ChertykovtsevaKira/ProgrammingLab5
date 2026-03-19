package ListOfCommands;

import Managers.CollectionManager;
import static Managers.CommandInvoker.collectionManager;

public class Show implements Command{
    String information = "show : вывести в стандартный поток вывода все элементы коллекции в строковом представлении";
    @Override
    public void execute(String ... args) {
        try{
            collectionManager.getCollectionFlat();
        }catch (NullPointerException e){
            System.out.println("Коллекция пуста");
        }

    }

    @Override
    public String getName() {
        return "show";
    }
    @Override
    public String getInf(){
        return information;
    }
}
