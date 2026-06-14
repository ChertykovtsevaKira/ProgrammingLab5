package packet.classes;

import java.io.Serializable;

public class FilterCriteria implements Serializable {
    private static final long serialVersionUID = 1L;

    private String expression;
    private FilterExpression filterExpression;

    public String getExpression() { return expression; }
    public void setExpression(String expression) { this.expression = expression; }

    public FilterExpression getFilterExpression() { return filterExpression; }
    public void setFilterExpression(FilterExpression filterExpression) {
        this.filterExpression = filterExpression;
    }
}