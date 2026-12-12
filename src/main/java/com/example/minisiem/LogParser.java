package com.example.minisiem;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class LogParser {

    public ArrayList<LogEvent> readLogFile(String filePath) {
        ArrayList<LogEvent> events = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;

            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] parts = line.split(",");

                if (parts.length == 3) {
                    String timestamp = parts[0].trim();
                    String ipAddress = parts[1].trim();
                    String status = parts[2].trim();

                    LogEvent event = new LogEvent(timestamp, ipAddress, status);
                    events.add(event);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading log file: " + e.getMessage());
        }

        return events;
    }
}