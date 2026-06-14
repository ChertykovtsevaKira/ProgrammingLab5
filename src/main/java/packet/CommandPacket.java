package packet;

import packet.classes.Flat;

import java.io.Serializable;

public class CommandPacket implements Serializable {
    private final String type;
    private final String[] args;
    private final Flat values;

    public CommandPacket(String type, String[] args, Flat values) {
        this.type = type;
        this.args = args;
        this.values = values;
    }

    public String[] getArgs() {
        return args;
    }

//    public Flat getValues() {
//        return values;
//    }
//
//    public String getType() {
//        return type;
//    }

}
