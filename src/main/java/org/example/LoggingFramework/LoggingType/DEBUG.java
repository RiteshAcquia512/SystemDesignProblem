package org.example.LoggingFramework.LoggingType;

public class DEBUG extends LogType {

    public DEBUG() {
        super("DEBUG");
    }

    @Override
    public String toString() {
        return "DEBUG{" +
                "logTypeName='" + getLogTypeName() + '\'' +
                '}';
    }
}
