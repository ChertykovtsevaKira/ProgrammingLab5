package server.modules;

import packet.Request;

import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;

public class ReadModule {
    private static final int BUFFER_SIZE = 65536;

    public Request read(SocketChannel clientChannel) throws IOException, ClassNotFoundException {
        ByteBuffer buffer = ByteBuffer.allocate(BUFFER_SIZE);
        int bytesRead = clientChannel.read(buffer);

        if (bytesRead == -1) {
            throw new EOFException("Client disconnected");
        }

        if (bytesRead == 0) {
            return null;
        }

        buffer.flip();
        byte[] bytes = new byte[buffer.remaining()];
        buffer.get(bytes);

        ByteArrayInputStream bais = new ByteArrayInputStream(bytes);
        DataInputStream dis = new DataInputStream(bais);

        int length = dis.readInt();
        byte[] data = new byte[length];
        dis.readFully(data);

        ByteArrayInputStream objectBais = new ByteArrayInputStream(data);
        ObjectInputStream ois = new ObjectInputStream(objectBais);
        return (Request) ois.readObject();
    }
}