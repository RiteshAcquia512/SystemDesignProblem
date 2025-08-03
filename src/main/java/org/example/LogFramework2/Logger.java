package org.example.LogFramework2;

import org.example.LogFramework2.LoggingChannel.LogDestination;

public class Logger {
    private LogConfig logConfig;

    public Logger(LogConfig logConfig) {
        this.logConfig = logConfig;
    }

    public void log(LogMessage message) {
        if (message.getLevel().ordinal() >= logConfig.getCurrentLogLevel().ordinal()) {
            for (LogDestination destination : logConfig.getDestinations()) {
                destination.log(message);
            }
        }
    }

    public void setLogLevel(LogLevel logLevel) {
        logConfig.setCurrentLogLevel(logLevel);
    }

    public void debug(String message) {
        log(new LogMessage(message, LogLevel.DEBUG));
    }

    public void info(String message) {
        log(new LogMessage(message, LogLevel.INFO));
    }

    public void warn(String message) {
        log(new LogMessage(message, LogLevel.WARN));
    }

    public void error(String message) {
        log(new LogMessage(message, LogLevel.ERROR));
    }

    public void fatal(String message) {
        log(new LogMessage(message, LogLevel.FATAL));
    }



    @Override
    public String toString() {
        return "Logger{" +
                "logConfig=" + logConfig +
                '}';
    }
}
