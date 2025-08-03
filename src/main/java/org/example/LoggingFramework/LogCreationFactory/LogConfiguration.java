package org.example.LoggingFramework.LogCreationFactory;

import org.example.LoggingFramework.LogStrategy.LoggingChannel;
import org.example.LoggingFramework.LoggingType.LogType;

public class LogConfiguration {
    private LogType logType;
    private LoggingChannel loggingChannel;

    public LogConfiguration(LogType logType, LoggingChannel loggingChannel) {
        this.logType = logType;
        this.loggingChannel = loggingChannel;
    }

    public void printLog(String message) {
        if (loggingChannel != null) {
            loggingChannel.log(message, logType);
        } else {
            System.out.println("No logging channel configured.");
        }
    }
}
