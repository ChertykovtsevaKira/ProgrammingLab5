package server.modules;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;

import static server.managers.ServerLogger.logger;

public class ConnectionModule {
    private final ServerSocketChannel serverChannel;
    private final int port;

    public ConnectionModule(int port) throws IOException {
        this.port = port;
        this.serverChannel = ServerSocketChannel.open();
        this.serverChannel.configureBlocking(false);
        this.serverChannel.bind(new InetSocketAddress(port));
        logger.info("ConnectionModule инициализирован на порту {}", port);
    }

    public SocketChannel accept() throws IOException {
        SocketChannel clientChannel = serverChannel.accept();
        if (clientChannel != null) {
            logger.info("Принято новое подключение от {}", clientChannel.getRemoteAddress());
        }
        return clientChannel;
    }

}
