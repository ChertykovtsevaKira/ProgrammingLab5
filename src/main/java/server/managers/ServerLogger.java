package server.managers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;

import java.util.UUID;

public class ServerLogger {
    public static final Logger logger = LoggerFactory.getLogger(ServerLogger.class);

    public static void setRequestId(String requestId) {
        MDC.put("requestId", requestId);
    }

    public static void clearRequestId() {
        MDC.remove("requestId");
    }

    public static String generateRequestId() {
        return UUID.randomUUID().toString().substring(0, 8);
    }

    public static Logger getLogger(Class<?> clazz) {
        return LoggerFactory.getLogger(clazz);
    }

    public static void setLogLevel(String level) {
        ch.qos.logback.classic.Logger rootLogger =
                (ch.qos.logback.classic.Logger) LoggerFactory.getLogger(Logger.ROOT_LOGGER_NAME);

        switch (level.toUpperCase()) {
            case "DEBUG":
                rootLogger.setLevel(ch.qos.logback.classic.Level.DEBUG);
                break;
            case "INFO":
                rootLogger.setLevel(ch.qos.logback.classic.Level.INFO);
                break;
            case "WARN":
                rootLogger.setLevel(ch.qos.logback.classic.Level.WARN);
                break;
            case "ERROR":
                rootLogger.setLevel(ch.qos.logback.classic.Level.ERROR);
                break;
            default:
                rootLogger.setLevel(ch.qos.logback.classic.Level.INFO);
        }
    }
}