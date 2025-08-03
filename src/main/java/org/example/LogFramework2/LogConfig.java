package org.example.LogFramework2;

import org.example.LogFramework2.LoggingChannel.LogDestination;

import java.util.List;

public class LogConfig {
    private LogLevel currentLogLevel;
    private List<LogDestination> destinations;

    public LogConfig(LogLevel currentLogLevel, List<LogDestination> destinations) {
        this.currentLogLevel = currentLogLevel;
        this.destinations = destinations;
    }

    public LogLevel getCurrentLogLevel() {
        return currentLogLevel;
    }

    public List<LogDestination> getDestinations() {
        return destinations;
    }

    public void setCurrentLogLevel(LogLevel currentLogLevel) {
        this.currentLogLevel = currentLogLevel;
    }
}
