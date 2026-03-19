package Classes;

import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import Managers.ManagerSetId;

public class Flat {
    private Long id; //Поле не может быть null, Значение поля должно быть больше 0, Значение этого поля должно быть уникальным, Значение этого поля должно генерироваться автоматически
    private String name; //Поле не может быть null, Строка не может быть пустой
    private Coordinates coordinates; //Поле не может быть null
    private java.time.LocalDateTime creationDate; //Поле не может быть null, Значение этого поля должно генерироваться автоматически
    private Float area; //Максимальное значение поля: 845, Значение поля должно быть больше 0
    private Long numberOfRooms; //Значение поля должно быть больше 0
    private Boolean furniture; //Поле не может быть null
    private Furnish furnish; //Поле не может быть null
    private Transport transport; //Поле может быть null
    private House house; //Поле может быть null

    public Flat(Long id, String name, Coordinates coordinates, LocalDateTime creationDate, Float area, Long numberOfRooms, Boolean furniture, Furnish furnish, Transport transport, House house) {
        this.id  = ManagerSetId.generateId();
        this.name = name;
        this.coordinates = coordinates;
        this.creationDate = LocalDateTime.now();
        this.area = area;
        this.numberOfRooms = numberOfRooms;
        this.furniture = furniture;
        this.furnish = furnish;
        this.transport = transport;
        this.house = house;
    }

}
