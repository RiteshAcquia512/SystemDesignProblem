package org.example.LogFramework2.LoggingChannel;

import org.example.LogFramework2.LogMessage;

public class ConsoleWrite implements LogDestination {

    @Override
    public synchronized void log(LogMessage message) {
        String formattedMessage = message.formatMessage();
        System.out.println("Writing to console: "+formattedMessage);
    }

    @Override
    public String toString() {
        return "ConsoleWrite{}";
    }
}
