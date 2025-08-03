package org.example.LoggingFramework;

import org.example.LoggingFramework.LogCreationFactory.LogConfiguration;

public class LogDemo {
    public static void main(String[] args) {
        // Create a logging channel
        LoggingFramework loggingFramework = LoggingFramework.getInstance();
        LogConfiguration logConfiguration = loggingFramework.createLogConfiguration("INFO", "Console");

        logConfiguration.printLog("Hello, this is an info message!");
    }
}
