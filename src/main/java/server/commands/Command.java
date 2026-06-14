package server.commands;

import packet.Request;
import packet.Response;

import java.io.IOException;
import java.nio.channels.SocketChannel;

public interface Command {
    String getName();

    String getInf();

    Response execute(Request request);

}
