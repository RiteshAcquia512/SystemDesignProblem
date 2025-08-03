package org.example.LoggingFramework3;

public enum LogLevel {
    DEBUG, INFO, WARNING, ERROR, FATAL;

    public String getLevel() {
        return this.name();
    }
}
