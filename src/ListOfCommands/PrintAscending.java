package ListOfCommands;


import static Managers.CommandInvoker.collectionManager;

public class PrintAscending implements Command {
    String information = "print_ascending : вывести элементы коллекции в порядке возрастания";

    @Override
    public void execute(String... args) {
        if (collectionManager.getSizeCollection() > 0) {
          collectionManager.showCollection();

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
