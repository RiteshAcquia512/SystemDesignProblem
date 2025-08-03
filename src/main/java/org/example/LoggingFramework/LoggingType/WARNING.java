package org.example.LoggingFramework.LoggingType;

public class WARNING extends LogType {

    public WARNING() {
        super("WARNING");
    }

    @Override
    public String toString() {
        return "WARNING{" +
                "logTypeName='" + getLogTypeName() + '\'' +
                '}';
    }
}
