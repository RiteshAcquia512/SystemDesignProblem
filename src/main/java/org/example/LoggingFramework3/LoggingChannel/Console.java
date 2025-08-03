package org.example.LoggingFramework3.LoggingChannel;

import org.example.LoggingFramework3.LogMessage;

public class Console implements LoggingChannel {

    @Override
    public void log(LogMessage message) {
        System.out.println("Writing to console" + message.formatMessage());
    }
}
