package org.example.LoggingFramework.LogStrategy;

import org.example.LoggingFramework.LoggingType.LogType;

public class Database implements LoggingChannel {

    @Override
    public void log(String message, LogType logType) {
        // Simulate logging to a database
        System.out.println("Logging to database...");
        String formattedMessage = String.format("[%s] %s: %s", logType, new java.util.Date(), message);
        // Here you would insert the formattedMessage into a database instead of printing it
        System.out.println(formattedMessage);
    }
}
