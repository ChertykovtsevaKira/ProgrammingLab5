package ListOfCommands;

import static Managers.CommandInvoker.collectionManager;

public class Clear implements Command {
    String information = "clear : очистить коллекцию";

    @Override
    public void execute(String... args) {
        if (collectionManager.getSizeCollection() > 0) {
            collectionManager.clearCollection();
            System.out.println("Коллекция очищена, размер " + collectionManager.getSizeCollection());
        } else {
            System.out.println("Коллекция пуста");
        }
    }

    @Override
    public String getName() {
        return "clear";
    }

    @Override
    public String getInf() {
        return information;
    }
}
