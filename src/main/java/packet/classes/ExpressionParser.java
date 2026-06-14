package packet.classes;

public class ExpressionParser {

    public static FilterExpression parse(String expression) {
        if (expression == null || expression.trim().isEmpty()) {
            return null;
        }

        expression = expression.trim();
        return parseExpression(expression, 0, expression.length());
    }

    private static FilterExpression parseExpression(String expr, int start, int end) {
        expr = expr.substring(start, end).trim();

        int parenCount = 0;
        int orPos = -1;
        int andPos = -1;

        for (int i = 0; i < expr.length(); i++) {
            char c = expr.charAt(i);
            if (c == '(') parenCount++;
            else if (c == ')') parenCount--;
            else if (parenCount == 0) {
                if (c == '|') {
                    if (i + 1 < expr.length() && expr.charAt(i + 1) == '|') {
                        orPos = i;
                        i++;
                    } else if (orPos == -1) {
                        orPos = i;
                    }
                } else if (c == '&') {
                    if (i + 1 < expr.length() && expr.charAt(i + 1) == '&') {
                        andPos = i;
                        i++;
                    } else if (andPos == -1) {
                        andPos = i;
                    }
                }
            }
        }

        if (orPos != -1) {
            FilterExpression left = parseExpression(expr, 0, orPos);
            FilterExpression right = parseExpression(expr, orPos + 1, expr.length());
            return new FilterExpression(left, "|", right);
        }

        if (andPos != -1) {
            FilterExpression left = parseExpression(expr, 0, andPos);
            FilterExpression right = parseExpression(expr, andPos + 1, expr.length());
            return new FilterExpression(left, "&", right);
        }

        if (expr.startsWith("(") && expr.endsWith(")")) {
            return parseExpression(expr, 1, expr.length() - 1);
        }

        return parseAtomic(expr);
    }

    private static FilterExpression parseAtomic(String expr) {
        expr = expr.trim();

        String[] operators = {".contains.", ".startsWith.", ".endsWith.", ">=", "<=", ">", "<", "="};

        for (String op : operators) {
            int pos = expr.indexOf(op);
            if (pos != -1) {
                String field = expr.substring(0, pos).trim();
                String value = expr.substring(pos + op.length()).trim();

                value = value.replaceAll("^\"|\"$", "");
                value = value.replaceAll("^'|'$", "");

                return new FilterExpression(field, op, value);
            }
        }

        throw new IllegalArgumentException("Неверный формат условия: " + expr);
    }
}