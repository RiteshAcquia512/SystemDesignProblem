package org.example.LoggingFramework3;

import org.example.LoggingFramework3.LoggingChannel.LoggingChannel;

import java.util.List;

public class LogConfig {
    private List<LoggingChannel>  loggingChannels;
    private LogLevel currentLogLevel;

    public LogConfig(List<LoggingChannel> loggingChannels, LogLevel currentLogLevel) {
        this.loggingChannels = loggingChannels;
        this.currentLogLevel = currentLogLevel;
    }

    public List<LoggingChannel> getLoggingChannels() {
        return loggingChannels;
    }

    public void setCurrentLogLevel(LogLevel currentLogLevel) {
        this.currentLogLevel = currentLogLevel;
    }

    public LogLevel getCurrentLogLevel() {
        return currentLogLevel;
    }

}
