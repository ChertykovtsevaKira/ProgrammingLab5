package packet.classes;

import java.io.Serializable;

public class House implements Serializable {
    private String name;
    private Long year; //Значение поля должно быть больше 0
    private Long numberOfLifts;

    public House(String name, Long year, Long numberOfLifts) {
        this.name = name;
        this.year = year;
        this.numberOfLifts = numberOfLifts;
    }

    public House(){}

    public String getName(){
        return name;
    }

    public  Long getYear(){
        return year;
    }

    public  Long getNumberOfLifts(){
        return numberOfLifts;
    }

    public void setName(String newname){
        this.name = newname;
    }
     public void setYear(Long y){
        this.year = y;
     }
     public void setNumberOfLifts(Long number){
        this.numberOfLifts = number;
     }
}


