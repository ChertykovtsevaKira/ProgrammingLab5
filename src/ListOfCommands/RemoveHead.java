package ListOfCommands;

import static Managers.CommandInvoker.collectionManager;

public class RemoveHead implements Command {
    String information = "remove_head : вывести первый элемент коллекции и удалить его";

    @Override
    public void execute(String... args) {

        if (collectionManager.getSizeCollection() > 0) {
            Long id = collectionManager.removeHead().getId();
            System.out.println("Элемент  с id=" + id + " удален");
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
