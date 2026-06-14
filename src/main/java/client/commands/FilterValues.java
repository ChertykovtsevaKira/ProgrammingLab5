package client.commands;

import packet.classes.FilterCriteria;
import packet.classes.ExpressionParser;
import packet.Request;
import packet.Response;

import java.io.IOException;
import java.nio.channels.SocketChannel;

import static client.ClientMain.receiveResponse;
import static client.ClientMain.sendRequest;

public class FilterValues implements Command {

    @Override
    public void execute(SocketChannel channel, String... args) throws IOException {
        if (args.length == 0) {
            System.out.println("Неверное число аргументов, пример использования команды:");
            System.out.println("  filter_values id>2");
            System.out.println("  filter_values (id>2)&(name.contains.\"m\")");
            System.out.println("  filter_values (id>2)|(furniture=false)");
            System.out.println("  filter_values (area>=50)&(name.startsWith.\"q\")");
            return;
        }

        StringBuilder expressionBuilder = new StringBuilder();
        for (int i = 0; i < args.length; i++) {
            if (i > 0) expressionBuilder.append(" ");
            expressionBuilder.append(args[i]);
        }

        String expression = expressionBuilder.toString();

        try {
            FilterCriteria criteria = new FilterCriteria();
            criteria.setExpression(expression);
            criteria.setFilterExpression(ExpressionParser.parse(expression));

            sendRequest(new Request("filter_values", null, criteria));
            Response response = receiveResponse();

            if (response != null) {
                System.out.println("\n" + response.getMessage());
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка в выражении: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Ошибка выполнения: " + e.getMessage());
        }
    }

    @Override
    public String getName() { return "filter_values"; }

    @Override
    public String getInf() { return "filter_values <expression> : фильтрация по выражению"; }
}