package org.example.LoggingFramework.LogStrategy;

import org.example.LoggingFramework.LoggingType.LogType;

public class LogChannel {
    private LoggingChannel loggingChannel;

    public static LoggingChannel createLoggingChannel(String channelType) {
        switch (channelType.toUpperCase()) {
            case "CONSOLE":
                return new Console();
            case "FILE":
                return new File();
            case "DATABASE":
                return new Database();
            default:
                throw new IllegalArgumentException("Unknown logging channel type: " + channelType);
        }
    }
}
