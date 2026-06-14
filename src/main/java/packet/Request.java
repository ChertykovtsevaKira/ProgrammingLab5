package packet;

import java.io.Serializable;

public class Request implements Serializable {
    private static final long serialVersionUID = 1L;
    private String commandName;

    public Request() {

    }

    public void setData(Object data) {
        this.data = data;
    }

    public void setCommandName(String commandName) {
        this.commandName = commandName;
    }

    public void setArgument(String argument) {
        this.argument = argument;
    }

    private Object data;
    private String argument;

    public Request(String commandName) {
        this.commandName = commandName;
        this.data = null;
        this.argument = null;
    }

    public Request(String commandName, Object data) {
        this.commandName = commandName;
        this.data = data;
        this.argument = null;
    }

    public Request(String commandName, String argument, Object data) {
        this.commandName = commandName;
        this.argument = argument;
        this.data = data;
    }

    public String getCommandName() {
        return commandName;
    }

    public Object getData() {
        return data;
    }

    public String getArgument() {
        return argument;
    }
}