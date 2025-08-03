package org.example.LoggingFramework.LogStrategy;

import org.example.LoggingFramework.LoggingType.LogType;

public class File implements LoggingChannel {

    @Override
    public void log(String message, LogType logType) {
        // Simulate logging to a file
        System.out.println("Logging to file...");
        String formattedMessage = String.format("[%s] %s: %s", logType, new java.util.Date(), message);
        // Here you would write the formattedMessage to a file instead of printing it
        System.out.println(formattedMessage);
    }
}
