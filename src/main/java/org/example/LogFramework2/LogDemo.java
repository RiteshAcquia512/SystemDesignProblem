package org.example.LogFramework2;

import org.example.LogFramework2.LoggingChannel.ConsoleWrite;
import org.example.LogFramework2.LoggingChannel.FileWrite;

import java.util.List;

public class LogDemo {
    public static void main(String[] args) {
        LogConfig logConfig = new LogConfig(
            LogLevel.INFO,
            List.of(new ConsoleWrite(), new FileWrite("src/main/java/org/example/LogFramework2/LoggingChannel/log.txt"))
        );

        Logger logger = new Logger(logConfig);

        logger.setLogLevel(LogLevel.DEBUG);

        logger.debug("This is a debug message");
        logger.info("This is an info message");
        logger.warn("This is a warning message");
    }
}
