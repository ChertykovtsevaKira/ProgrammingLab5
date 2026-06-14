package server.modules;

import packet.Response;

import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;

public class WriteModule {

    public void write(SocketChannel clientChannel, Response response) throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ObjectOutputStream oos = new ObjectOutputStream(baos);
        oos.writeObject(response);
        oos.flush();
        byte[] responseData = baos.toByteArray();

        ByteBuffer buffer = ByteBuffer.allocate(4 + responseData.length);
        buffer.putInt(responseData.length);
        buffer.put(responseData);
        buffer.flip();

        while (buffer.hasRemaining()) {
            clientChannel.write(buffer);
        }
    }
}