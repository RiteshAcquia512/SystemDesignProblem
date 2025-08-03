package org.example.LogFramework2.LoggingChannel;

import org.example.LogFramework2.LogLevel;
import org.example.LogFramework2.LogMessage;

import java.io.FileWriter;
import java.io.IOException;

public class FileWrite implements LogDestination {
    private String filePath;

    public FileWrite(String filePath) {
        this.filePath = filePath;
    }

    @Override
    public synchronized void log(LogMessage message) {
        System.out.println("Writing to file: ");
        try(FileWriter writer = new FileWriter(filePath, true)) {
            String formattedMessage = message.formatMessage() + "\n";
            writer.write(formattedMessage);
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }
    }

}
