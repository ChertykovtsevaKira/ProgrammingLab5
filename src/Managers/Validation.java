package Managers;

import Classes.*;

import java.time.LocalDateTime;
import java.util.Scanner;

public class Validation {
    static Scanner scanner = new Scanner(System.in);

    public static Flat checkValidation() {
        String name = getName();
        Coordinates coordinates = new Coordinates(getCoordinateX(), getCoordinateY());
        Float area = getArea();
        Long numberOfRooms = getNumberOfRooms();
        Boolean furniture = getFurniture();
        House house = getHouse();
        Furnish furnish = getFurnish();
        Transport transport = getTransport();
        return new Flat(name, coordinates, area, numberOfRooms, furniture, furnish, transport, house);
    }


    public static String getName() {
        while (true) {
            System.out.println("Введите name: ");
            String name = scanner.nextLine().trim();
            if (!name.trim().isEmpty()) {
                System.out.println("Результат сохранен");
                return name;
            } else {
                System.out.println("Введен неправильный формат данных, поле не может быть пустым, попробуйте еще раз:");
            }
        }
    }

    public static Float getCoordinateX() {
        while (true) {
            try {
                System.out.println("Введите X:");
                Float X = Float.parseFloat(scanner.nextLine().trim());
                if (X <= 243) {
                    System.out.println("Результат сохранен");
                    return X;
                } else {
                    System.out.println("Число не может превышать 243");
                }
            } catch (NumberFormatException e) {
                System.out.println("Некорректный ввод данных, введите число");
            }
        }
    }

    public static Float getCoordinateY() {
        while (true) {
            try {
                System.out.println("Введите Y:");
                Float Y = Float.parseFloat(scanner.nextLine().trim());
                if (Y >= -634) {
                    System.out.println("Результат сохранен");
                    return Y;
                } else {
                    System.out.println("Число не может быть меньше -634");
                }
            } catch (NumberFormatException e) {
                System.out.println("Некорректный ввод данных, введите число");
            }
        }
    }

    public static Float getArea() {
        while (true) {
            try {
                System.out.println("Введите area:");
                Float area = Float.parseFloat(scanner.nextLine().trim());
                if (area > 0 && area < 845) {
                    System.out.println("Результат сохранен");
                    return area;
                } else {
                    System.out.println("Число не может превышать 845 и должно быть больше нуля");
                }
            } catch (NumberFormatException e) {
                System.out.println("Некорректный ввод данных, введите число");
            }
        }
    }

    public static Long getNumberOfRooms() {
        while (true) {
            try {
                System.out.println("Введите numberOfrooms:");
                Long numberOfrooms = Long.parseLong(scanner.nextLine().trim());
                if (numberOfrooms > 0) {
                    System.out.println("Результат сохранен");
                    return numberOfrooms;
                } else {
                    System.out.println("Некорректный ввод данных, значение должно быть больше нуля");
                }
            } catch (NumberFormatException e) {
                System.out.println("Некорректный ввод данных, введите число");
            }
        }
    }

    public static Boolean getFurniture() {
        while (true) {
            System.out.println("Введите значение для Furniture(true(1)/false(2)):");
            String furnish = scanner.nextLine().trim();
            if (furnish.trim().equals("true") || furnish.trim().equals("1")) {
                System.out.println("Результат сохранен");
                return true;
            } else if (furnish.trim().equals("false") || furnish.trim().equals("2")) {
                System.out.println("Результат сохранен");
                return false;
            } else {
                System.out.println("Ошибка при вводе furnish");
            }
        }
    }

    public static House getHouse() {
        String name = getHousename();
        Long year = getHouseYear();
        Long numberOfLifts = getHouseYnumberOfLifts();
        return new House(name, year, numberOfLifts);
    }

    public static String getHousename() {
        while (true) {
            System.out.println("Введите name для поля House: ");
            String name = scanner.nextLine().trim();
            System.out.println("Результат сохранен");
            return name;
        }
    }

    public static Long getHouseYear() {
        while (true) {
            try {
                System.out.println("Введите year: ");
                Long year = Long.parseLong(scanner.nextLine().trim());
                if (!year.equals(0)) {
                    System.out.println("Результат сохранен");
                    return year;

                } else {
                    System.out.println("Некорректный ввод данных, значение должно быть больше нуля");
                }
            } catch (NumberFormatException e) {
                System.out.println("Некорректный ввод данных, введите число");
            }
        }
    }

    public static Long getHouseYnumberOfLifts() {
        while (true) {
            try {
                System.out.println("Введите numberOfLifts: ");
                Long numberOfLifts = Long.parseLong(scanner.nextLine().trim());
                if (!numberOfLifts.equals(0)) {
                    System.out.println("Результат сохранен");
                    return numberOfLifts;

                } else {
                    System.out.println("Некорректный ввод данных, значение должно быть больше нуля");
                }
            } catch (NumberFormatException e) {
                System.out.println("Некорректный ввод данных, введите число");
            }
        }
    }

    public static Furnish getFurnish() {
        while (true) {
            System.out.println("Введите furnish из допустимых вариантов (DESIGNER(1), NONE(2), FINE(3), LITTLE(4))");
            String newfurnish = scanner.nextLine().trim();
            try {
                Furnish furnish;
                if (newfurnish.equals("1") || newfurnish.equals("2") || newfurnish.equals("3") || newfurnish.equals("4")) {
                    furnish = Furnish.getFromNumber(newfurnish);
                    System.out.println("Результат сохранен");
                    return furnish;
                } else {
                    furnish = Furnish.valueOf(newfurnish);
                    System.out.println("Результат сохранен");
                    return furnish;
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Некорректный ввод значения ");
            }
        }
    }

    public static Transport getTransport() {
        while (true) {
            System.out.println("Введите transport из допустимых вариантов (FEW(1), NONE(2), LITTLE(3))");
            String newTransport = scanner.nextLine().trim();
            try {
                Transport transport;
                if (newTransport.equals("1") || newTransport.equals("2") || newTransport.equals("3")) {
                    transport = Transport.getFromNumber(newTransport);
                    System.out.println("Результат сохранен");
                    return transport;
                } else {
                    transport = Transport.valueOf(newTransport);
                    System.out.println("Результат сохранен");
                    return transport;
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Некорректный ввод значения ");
            }
        }
    }
}


