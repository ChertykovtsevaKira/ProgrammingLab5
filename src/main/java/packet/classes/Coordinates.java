package packet.classes;

import java.io.Serializable;

public class  Coordinates implements Serializable {
    private float x;//Максимальное значение поля: 243
    private Float y; //Значение поля должно быть больше -634, Поле не может быть null


    public Coordinates(float x, Float y) {
        this.x = x;
        this.y = y;
    }

    public Coordinates(){}

    public float getX() {
        return this.x;
    }

    public Float getY() {
        return this.y;
    }

    public void setX(float x) {
        this.x = x;
    }

    public void setY(Float y) {
        this.y = y;
    }

}
