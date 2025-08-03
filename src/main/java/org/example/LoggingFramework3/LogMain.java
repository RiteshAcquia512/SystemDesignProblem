package org.example.LoggingFramework3;

import org.example.LoggingFramework3.LoggingChannel.Console;
import org.example.LoggingFramework3.LoggingChannel.File;

import java.util.List;


public class LogMain {
    public static void main(String[] args) {
        LogConfig logConfig = new LogConfig(
                List.of(new Console(), new File("src/main/java/org/example/LoggingFramework3/logs.txt")),
                LogLevel.INFO
        );

        Logger logger = Logger.getInstance(logConfig);
        logger.debug("This is a debug message");
        logger.info("This is an info message");

        logger.setLogLevel(LogLevel.DEBUG);
        logger.debug("This is a debug message");

    }
}
