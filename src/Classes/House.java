package Classes;

public class House {
    private String name;
    private Long year; //Значение поля должно быть больше 0
    private Long numberOfLifts;

    public House(String name, Long year, Long numberOfLifts) {
        this.name = name;
        this.year = year;
        this.numberOfLifts = numberOfLifts;
    }
    public String getHouseName(){
        return name;
    }
    public  Long getHouseYear(){
        return year;
    }
    public  Long getNumberOfLifts(){
        return numberOfLifts;
    }
}


