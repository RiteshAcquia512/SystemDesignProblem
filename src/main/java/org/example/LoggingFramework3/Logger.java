package org.example.LoggingFramework3;

import org.example.LoggingFramework3.LoggingChannel.LoggingChannel;

public class Logger {
    private LogConfig logConfig;
    private static Logger logger;

    private Logger(LogConfig logConfig) {
        this.logConfig = logConfig;
    }

    public synchronized static Logger getInstance(LogConfig logConfig) {
        if (logger == null) {
            logger = new Logger(logConfig);
        }
        return logger;
    }

    public void log(LogMessage message) {

        if (message.getLevel().ordinal() >= logConfig.getCurrentLogLevel().ordinal()) {
            for (LoggingChannel channel : logConfig.getLoggingChannels()) {
                channel.log(message);
            }
        }
    }

    public void setLogLevel(LogLevel level) {
        logConfig.setCurrentLogLevel(level);
    }

    public void debug(String message) {
        log(new LogMessage(message, LogLevel.DEBUG));
    }

    public void info(String message) {
        log(new LogMessage(message, LogLevel.INFO));
    }

    public void warning(String message) {
        log(new LogMessage(message, LogLevel.WARNING));
    }

    public void error(String message) {
        log(new LogMessage(message, LogLevel.ERROR));
    }

    public void fatal(String message) {
        log(new LogMessage(message, LogLevel.FATAL));
    }
}
