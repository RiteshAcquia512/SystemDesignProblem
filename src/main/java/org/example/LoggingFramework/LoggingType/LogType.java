package org.example.LoggingFramework.LoggingType;

public abstract class LogType {
    private String logTypeName;

    LogType(String logTypeName) {
        this.logTypeName = logTypeName;
    }

    public String getLogTypeName() {
        return logTypeName;
    }

    @Override
    public String toString() {
        return "LogType{" +
                "logTypeName='" + logTypeName + '\'' +
                '}';
    }
}
