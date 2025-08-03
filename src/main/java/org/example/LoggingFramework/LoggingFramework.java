package org.example.LoggingFramework;

import org.example.LoggingFramework.LogCreationFactory.LogConfiguration;
import org.example.LoggingFramework.LogStrategy.LogChannel;
import org.example.LoggingFramework.LogStrategy.LoggingChannel;
import org.example.LoggingFramework.LoggingType.DEBUG;
import org.example.LoggingFramework.LoggingType.ERROR;
import org.example.LoggingFramework.LoggingType.INFO;
import org.example.LoggingFramework.LoggingType.LogType;
import org.example.LoggingFramework.LoggingType.WARNING;

public class LoggingFramework {
    private static LoggingFramework instance;

    private LoggingFramework() {
        // Private constructor to prevent instantiation
    }

    public static LoggingFramework getInstance() {
        if (instance == null) {
            instance = new LoggingFramework();
        }
        return instance;
    }

    private LogType createLogType(String logTypeName) {
        if (logTypeName == null || logTypeName.isEmpty()) {
            throw new IllegalArgumentException("Log type name cannot be null or empty");
        }

        switch (logTypeName.toLowerCase()) {
            case "error":
                return new ERROR();
            case "info":
                return new INFO();
            case "debug":
                return new DEBUG();
            case "warn":
                return new WARNING();
            default:
                throw new IllegalArgumentException("Unknown log type: " + logTypeName);
        }

    }

    public LogConfiguration createLogConfiguration(String logType, String  loggingChannel) {
        if (logType == null || loggingChannel == null) {
            throw new IllegalArgumentException("Log type and logging channel cannot be null");
        }

        LogType type = createLogType(logType);
        LoggingChannel loggingChannelInstance = LogChannel.createLoggingChannel(loggingChannel);

        return new LogConfiguration(type, loggingChannelInstance);
    }


}
