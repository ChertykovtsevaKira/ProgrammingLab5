package Classes;

public enum Furnish  {
    DESIGNER("1"),
    NONE("2"),
    FINE("3"),
    LITTLE("4");

    private final String number;
    Furnish(String number) {
        this.number = number;
    }
    public String getNumber(){
        return this.number;
    }
    public static Furnish getFromNumber(String number){
        for(Furnish furnish: Furnish.values()){
            if(furnish.number.equals(number)){
                return furnish;
            }
        }throw new IllegalArgumentException("Введен неверный номер:" + number);
    }
}
