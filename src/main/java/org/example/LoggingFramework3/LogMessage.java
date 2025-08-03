package org.example.LoggingFramework3;

import java.util.Date;

public class LogMessage {
    private  String message;
    private  LogLevel level;
    private Date timestamp;

    public LogMessage(String message, LogLevel level) {
        this.message = message;
        this.level = level;
        this.timestamp = new Date();
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LogLevel getLevel() {
        return level;
    }

    public void setLevel(LogLevel level) {
        this.level = level;
    }

    public Date getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Date timestamp) {
        this.timestamp = timestamp;
    }

    public String formatMessage() {
        return String.format("[%s] %s: %s", timestamp, level.getLevel(), message);
    }
}
