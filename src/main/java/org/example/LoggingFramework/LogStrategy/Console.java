package org.example.LoggingFramework.LogStrategy;

import org.example.LoggingFramework.LoggingType.LogType;

public class Console implements LoggingChannel {

    @Override
    public void log(String message, LogType logType) {
        System.out.println("Logging to console...");
        String formattedMessage = String.format("[%s] %s: %s", logType, new java.util.Date(), message);
        System.out.println(formattedMessage);
    }
}
