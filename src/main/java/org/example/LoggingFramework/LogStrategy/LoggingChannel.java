package org.example.LoggingFramework.LogStrategy;

import org.example.LoggingFramework.LoggingType.LogType;

public interface LoggingChannel {
    void log(String message, LogType logType);
}
