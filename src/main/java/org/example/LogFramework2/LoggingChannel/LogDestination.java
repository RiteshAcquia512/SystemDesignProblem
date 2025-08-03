package org.example.LogFramework2.LoggingChannel;

import org.example.LogFramework2.LogLevel;
import org.example.LogFramework2.LogMessage;

public interface LogDestination {
    void log(LogMessage message);
}
