package packet.classes;

import java.io.Serializable;
import java.util.function.Predicate;

public class FilterExpression implements Serializable {
    private static final long serialVersionUID = 1L;

    private String field;
    private String operator;
    private String value;
    private FilterExpression left;
    private FilterExpression right;
    private String logicalOperator; // "&" или "|"
    private boolean isCompound;

    public FilterExpression(String field, String operator, String value) {
        this.field = field;
        this.operator = operator;
        this.value = value;
        this.isCompound = false;
    }

    public FilterExpression(FilterExpression left, String logicalOperator, FilterExpression right) {
        this.left = left;
        this.logicalOperator = logicalOperator;
        this.right = right;
        this.isCompound = true;
    }

    public boolean isCompound() { return isCompound; }
    public String getField() { return field; }
    public String getOperator() { return operator; }
    public String getValue() { return value; }
    public FilterExpression getLeft() { return left; }
    public FilterExpression getRight() { return right; }
    public String getLogicalOperator() { return logicalOperator; }
}