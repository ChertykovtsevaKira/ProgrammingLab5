package network;

import packet.Message;
import java.io.*;
import java.nio.ByteBuffer;
import java.util.zip.CRC32;

public class AdvancedProtocol implements Protocol {
    private static final byte VERSION = 0x01;
    private static final int FIXED_HEADER_SIZE = 15;
    private static final int CRC_SIZE = 2;

    @Override
    public ByteBuffer encode(Message message) {
        try {
            ByteArrayOutputStream dataStream = new ByteArrayOutputStream();
            ObjectOutputStream dataOos = new ObjectOutputStream(dataStream);
            dataOos.writeObject(message.getPayload());
            byte[] payloadBytes = dataStream.toByteArray();

            byte[] commandBytes = message.getCommandName().getBytes("UTF-8");

            CRC32 crc = new CRC32();
            crc.update(commandBytes);
            crc.update(payloadBytes);

            int totalSize = FIXED_HEADER_SIZE + commandBytes.length + payloadBytes.length + CRC_SIZE;
            ByteBuffer buffer = ByteBuffer.allocate(totalSize);

            buffer.put(VERSION);
            buffer.putInt(commandBytes.length + payloadBytes.length + CRC_SIZE);
            buffer.putLong(message.getRequestId().hashCode());
            buffer.putShort((short) commandBytes.length);
            buffer.put(commandBytes);
            buffer.put(payloadBytes);
            buffer.putShort((short)(crc.getValue() & 0xFFFF));

            buffer.flip();
            return buffer;
        } catch (IOException e) {
            throw new RuntimeException("Error encoding message", e);
        }
    }

    @Override
    public Message decode(ByteBuffer buffer) {
        if (buffer.remaining() < FIXED_HEADER_SIZE + CRC_SIZE) {
            return null;
        }

        buffer.mark();

        byte version = buffer.get();
        if (version != VERSION) {
            buffer.reset();
            throw new RuntimeException("Unsupported version: " + version);
        }

        int length = buffer.getInt();

        if (buffer.remaining() < length) {
            buffer.reset();
            return null;
        }

        long requestIdHash = buffer.getLong();

        short cmdLen = buffer.getShort();
        byte[] commandBytes = new byte[cmdLen];
        buffer.get(commandBytes);
        String command = new String(commandBytes, java.nio.charset.StandardCharsets.UTF_8);

        int payloadLen = length - cmdLen - CRC_SIZE;
        byte[] payloadBytes = new byte[payloadLen];
        buffer.get(payloadBytes);

        short receivedCrc = buffer.getShort();

        CRC32 crc = new CRC32();
        crc.update(commandBytes);
        crc.update(payloadBytes);
        short calculatedCrc = (short)(crc.getValue() & 0xFFFF);

        if (calculatedCrc != receivedCrc) {
            throw new RuntimeException("CRC mismatch");
        }

        try {
            ByteArrayInputStream bais = new ByteArrayInputStream(payloadBytes);
            ObjectInputStream ois = new ObjectInputStream(bais);
            Object payload = ois.readObject();

            Message message = new Message();
            message.setRequestId(String.valueOf(requestIdHash));
            message.setCommandName(command);
            message.setPayload(payload);
            return message;

        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException("Error deserializing payload", e);
        }
    }

    @Override
    public boolean hasCompleteFrame(ByteBuffer buffer) {
        if (buffer.remaining() < FIXED_HEADER_SIZE + CRC_SIZE) {
            return false;
        }

        buffer.mark();
        buffer.get(); // version
        int length = buffer.getInt();
        buffer.reset();

        return buffer.remaining() >= (FIXED_HEADER_SIZE + length);
    }

    @Override
    public int getHeaderSize() {
        return FIXED_HEADER_SIZE + CRC_SIZE;
    }
}