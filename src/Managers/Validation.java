package Managers;

import Classes.*;

import java.util.Scanner;

public class Validation {
    Scanner scanner = new Scanner(System.in);

    public Flat checkValidation() {
        return null;
    }

    public String getName() {
        while (true) {
            System.out.println("Введите name: ");
            String name = scanner.nextLine();
            if (name instanceof String && name != null) {
                System.out.println("Результат сохранен");
                return name;
            } else {
                System.out.println("Введен неправильный формат данных, поле не может быть пустым, попробуйте еще раз:");
            }
        }

    }

    public Float getCoordinateX() {
        while (true) {
            try {
                System.out.println("Введите X:");
                Float X = Float.parseFloat(scanner.nextLine());
                System.out.println("Результат сохранен");
                return X;
            } catch (NullPointerException e) {
                System.out.println();
            }
        }
    }

    public Float getCoordinateY() {
        while (true) {
            try {
                System.out.println("Введите X:");
                Float Y = Float.parseFloat(scanner.nextLine());
                System.out.println("Результат сохранен");
                return Y;
            } catch (NullPointerException e) {
                System.out.println();
            }
        }
    }
    public Float getArea(){
        while (true){
            System.out.println("Введите area:");
            Float area = Float.parseFloat(scanner.nextLine());
            if(area <= 845 && area >0) {
                System.out.println("Результат сохранен");
                return area;
            }else{
                System.out.println("Некорректный ввод данных, значение должно быть больше нуля и не более 845");
            }
        }
    }
    public Long getNumberOfRooms(){
        while (true){
            System.out.println("Введите numberOfrooms:");
            Long numberOfrooms = Long.parseLong(scanner.nextLine());
            if (numberOfrooms > 0){
                System.out.println("Результат сохранен");
                return numberOfrooms;
            }else{System.out.println("Некорректный ввод данных, значение должно быть больше нуля");
            }

            }
        }

    }


