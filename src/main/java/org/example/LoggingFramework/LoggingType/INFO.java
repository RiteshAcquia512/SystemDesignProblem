package org.example.LoggingFramework.LoggingType;

public class INFO extends LogType {

    public INFO() {
        super("INFO");
    }

    @Override
    public String toString() {
        return "INFO{" +
                "logTypeName='" + getLogTypeName() + '\'' +
                '}';
    }
}
