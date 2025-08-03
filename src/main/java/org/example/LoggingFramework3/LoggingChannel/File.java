package org.example.LoggingFramework3.LoggingChannel;

import org.example.LoggingFramework3.LogMessage;

import java.io.FileWriter;
import java.io.IOException;

public class File implements LoggingChannel {
    private String filePath;

    public File(String filePath) {
        this.filePath = filePath;
    }

    @Override
    public void log(LogMessage message) {
        try(FileWriter writer = new FileWriter(filePath, true)) {
            String formattedMessage = message.formatMessage() + "\n";
            writer.write(formattedMessage);
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }
    }
}
