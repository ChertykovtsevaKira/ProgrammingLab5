package packet.classes;

import java.io.Serializable;
import java.time.LocalDateTime;

import packet.ManagerSetId;

public class Flat implements Comparable<Flat>, Serializable {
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
        this.id = id;
        this.name = name;
        this.coordinates = coordinates;
        this.creationDate = creationDate;
        this.area = area;
        this.numberOfRooms = numberOfRooms;
        this.furniture = furniture;
        this.furnish = furnish;
        this.transport = transport;
        this.house = house;
    }

    public Flat(String name, Coordinates coordinates, Float area, Long numberOfRooms, Boolean furniture, Furnish furnish, Transport transport, House house) {
        this.id = ManagerSetId.generateId();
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

    public Flat(){}


    public Long getId() {
        return this.id;
    }

    @Override
    public int compareTo(Flat o) {
        return this.id.compareTo(o.id);
    }

    public String getName() {
        return this.name;
    }

    public Coordinates getCoordinates() {
        return this.coordinates;
    }

    public LocalDateTime getCreationDate() {
        return this.creationDate;
    }

    public Float getArea() {
        return this.area;
    }

    public Long getNumberOfRooms() {
        return this.numberOfRooms;
    }

    public void setId(Long newId) {
        this.id = newId;
    }

    public Boolean getFurniture() {
        return this.furniture;
    }

    public Furnish getFurnish() {
        return this.furnish;
    }

    public Transport getTransport() {
        return this.transport;
    }

    public House getHouse() {
        return this.house;
    }

    public void setName(String newName) {
        this.name = newName;
    }

    public void setCoordinates(Coordinates newcoordinates) {
        this.coordinates = newcoordinates;
    }

    public void setCreationDate(LocalDateTime time) {
        this.creationDate = time;
    }

    public void setArea(Float newarea) {
        this.area = newarea;
    }

    public void setNumberOfRooms(Long num) {
        this.numberOfRooms = num;
    }

    public void setFurniture(Boolean furniture1) {
        this.furniture = furniture1;
    }

    public void setFurnish(Furnish f) {
        this.furnish = f;
    }

    public void setTransport(Transport t) {
        this.transport = t;
    }

    public void setHouse(House h) {
        this.house = h;
    }


}
