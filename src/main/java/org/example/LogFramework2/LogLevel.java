package org.example.LogFramework2;

public enum LogLevel {
    DEBUG,
    INFO,
    WARN,
    ERROR,
    FATAL;

    public String getLevel() {
        return this.name();
    }

    @Override
    public String toString() {
        return this.name();
    }
}
