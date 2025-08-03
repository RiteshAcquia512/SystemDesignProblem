package org.example.LoggingFramework;

import org.example.LoggingFramework.LoggingType.LogType;

import java.util.Date;

public class LogMessage {
    private String message;
    private LogType logType;
    private Date timestamp;

    public LogMessage(String message, LogType logType) {
        this.message = message;
        this.logType = logType;
        this.timestamp = new Date();
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LogType getLogType() {
        return logType;
    }

    public void setLogType(LogType logType) {
        this.logType = logType;
    }

    public Date getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Date timestamp) {
        this.timestamp = timestamp;
    }

    @Override
    public String toString() {
        return "LogMessage{" +
                "message='" + message + '\'' +
                ", logType=" + logType +
                ", timestamp=" + timestamp +
                '}';
    }
}
