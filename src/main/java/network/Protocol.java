package network;

import packet.Message;
import java.nio.ByteBuffer;

public interface Protocol {
    ByteBuffer encode(Message message);
    Message decode(ByteBuffer buffer);
    boolean hasCompleteFrame(ByteBuffer buffer);
    int getHeaderSize();
}