package server.commands;

import packet.classes.FilterCriteria;
import packet.classes.FilterExpression;
import packet.Request;
import packet.Response;
import packet.classes.Flat;

import java.util.List;
import java.util.stream.Collectors;

import static server.managers.CommandInvoker.collectionManager;

public class FilterValues implements Command {

    @Override
    public Response execute(Request request) {
        FilterCriteria c = (FilterCriteria) request.getData();

        if (c.getFilterExpression() == null) {
            return new Response(400, "Не указано выражение для фильтрации", null);
        }

        try {
            var predicate = createPredicate(c.getFilterExpression());

            List<Flat> result = collectionManager.getCollection().stream()
                    .filter(predicate)
                    .collect(Collectors.toList());

            if (result.isEmpty()) {
                return new Response(200, "По заданным критериям ничего не найдено", null);
            }

            StringBuilder string = new StringBuilder("Найдено элементов: " + result.size() + "\n\n");
            for (int i = 0; i < result.size(); i++) {
                string.append(String.format("%d. %s\n", i + 1,
                        collectionManager.formatFlatToString(result.get(i))));
            }

            return new Response(200, string.toString(), result);

        } catch (Exception e) {
            return new Response(400, "Ошибка фильтрации: " + e.getMessage(), null);
        }
    }

    private java.util.function.Predicate<Flat> createPredicate(FilterExpression expr) {
        if (expr.isCompound()) {
            var leftPredicate = createPredicate(expr.getLeft());
            var rightPredicate = createPredicate(expr.getRight());

            if ("&".equals(expr.getLogicalOperator())) {
                return leftPredicate.and(rightPredicate);
            } else {
                return leftPredicate.or(rightPredicate);
            }
        } else {
            return createAtomicPredicate(expr);
        }
    }

    private java.util.function.Predicate<Flat> createAtomicPredicate(FilterExpression expr) {
        String field = expr.getField();
        String operator = expr.getOperator();
        String value = expr.getValue();

        switch (field.toLowerCase()) {
            case "id":
                return createLongPredicate(flat -> flat.getId() != null ? flat.getId() : 0L,
                        parseLong(value), operator);

            case "name":
                return createStringPredicate(flat -> flat.getName(), value, operator);

            case "area":
                return createFloatPredicate(flat -> flat.getArea() != null ? flat.getArea() : 0f,
                        parseFloat(value), operator);

            case "numberofrooms":
                return createLongPredicate(flat -> flat.getNumberOfRooms() != null ?
                        flat.getNumberOfRooms() : 0L, parseLong(value), operator);

            case "furniture":
                return flat -> {
                    Boolean fieldValue = flat.getFurniture();
                    if (fieldValue == null) return false;
                    Boolean compareValue = Boolean.parseBoolean(value);
                    return "=".equals(operator) ? fieldValue.equals(compareValue) :
                            "!=".equals(operator) ? !fieldValue.equals(compareValue) : false;
                };

            case "furnish":
                return createStringPredicate(flat -> flat.getFurnish() != null ?
                        flat.getFurnish().toString() : null, value, operator);

            case "transport":
                return createStringPredicate(flat -> flat.getTransport() != null ?
                        flat.getTransport().toString() : null, value, operator);

            case "coordinates.x":
                return createFloatPredicate(flat -> flat.getCoordinates() != null ?
                        flat.getCoordinates().getX() : 0f, parseFloat(value), operator);

            case "coordinates.y":
                return createFloatPredicate(flat -> flat.getCoordinates() != null ?
                        flat.getCoordinates().getY() : 0f, parseFloat(value), operator);

            case "house.name":
                return createStringPredicate(flat -> flat.getHouse() != null ?
                        flat.getHouse().getName() : null, value, operator);

            case "house.year":
                return createLongPredicate(flat -> flat.getHouse() != null &&
                                flat.getHouse().getYear() != null ? flat.getHouse().getYear() : 0L,
                        parseLong(value), operator);

            case "house.numberoflifts":
                return createLongPredicate(flat -> flat.getHouse() != null &&
                        flat.getHouse().getNumberOfLifts() != null ?
                        flat.getHouse().getNumberOfLifts() : 0L, parseLong(value), operator);

            default:
                throw new IllegalArgumentException("Неизвестное поле: " + field);
        }
    }

    private java.util.function.Predicate<Flat> createLongPredicate(
            java.util.function.Function<Flat, Long> getter, Long value, String operator) {
        return flat -> {
            long fieldValue = getter.apply(flat);
            return compare(fieldValue, value, operator);
        };
    }

    private java.util.function.Predicate<Flat> createFloatPredicate(
            java.util.function.Function<Flat, Float> getter, Float value, String operator) {
        return flat -> {
            float fieldValue = getter.apply(flat);
            return compare(fieldValue, value, operator);
        };
    }

    private java.util.function.Predicate<Flat> createStringPredicate(
            java.util.function.Function<Flat, String> getter, String value, String operator) {
        return flat -> {
            String fieldValue = getter.apply(flat);
            if (fieldValue == null) return false;

            switch (operator) {
                case ".contains.":
                    return fieldValue.toLowerCase().contains(value.toLowerCase());
                case ".startsWith.":
                    return fieldValue.toLowerCase().startsWith(value.toLowerCase());
                case ".endsWith.":
                    return fieldValue.toLowerCase().endsWith(value.toLowerCase());
                case "=":
                    return fieldValue.equalsIgnoreCase(value);
                case "!=":
                    return !fieldValue.equalsIgnoreCase(value);
                default:
                    return false;
            }
        };
    }

    private boolean compare(long a, long b, String op) {
        switch (op) {
            case ">": return a > b;
            case "<": return a < b;
            case ">=": return a >= b;
            case "<=": return a <= b;
            case "=": return a == b;
            case "!=": return a != b;
            default: return false;
        }
    }

    private boolean compare(float a, float b, String op) {
        switch (op) {
            case ">": return a > b;
            case "<": return a < b;
            case ">=": return a >= b;
            case "<=": return a <= b;
            case "=": return Math.abs(a - b) < 0.001f;
            case "!=": return Math.abs(a - b) >= 0.001f;
            default: return false;
        }
    }

    private Long parseLong(String value) {
        try {
            return Long.parseLong(value);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Неверное числовое значение: " + value);
        }
    }

    private Float parseFloat(String value) {
        try {
            return Float.parseFloat(value);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Неверное числовое значение: " + value);
        }
    }

    @Override
    public String getName() { return "filter_values"; }

    @Override
    public String getInf() { return "filter_values <expression> : фильтрация по выражению"; }
}