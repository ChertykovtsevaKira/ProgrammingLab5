package Classes;

public enum Transport {
    FEW("1"),
    NONE("2"),
    LITTLE("3");

    private final String number;

    Transport(String number) {
        this.number = number;
    }

    public String getNumber() {
        return this.number;
    }

    public static Transport getFromNumber(String number) {
        for (Transport transport : Transport.values()) {
            if (transport.number.equals(number)) {
                return transport;
            }
        }throw new IllegalArgumentException("Введен неверный номер:" + number);
    }
}
