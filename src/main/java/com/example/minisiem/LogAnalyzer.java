package com.example.minisiem;

import java.util.ArrayList;

public class LogAnalyzer {

    public int getTotalLogs(ArrayList<LogEvent> events) {
        return events.size();
    }

    public int getFailedLoginCount(ArrayList<LogEvent> events) {
        int failedCount = 0;

        for (LogEvent event : events) {
            if (event.getStatus().equalsIgnoreCase("LOGIN_FAILED")) {
                failedCount++;
            }
        }

        return failedCount;
    }

    public int getSuccessLoginCount(ArrayList<LogEvent> events) {
        int successCount = 0;

        for (LogEvent event : events) {
            if (event.getStatus().equalsIgnoreCase("LOGIN_SUCCESS")) {
                successCount++;
            }
        }

        return successCount;
    }

    public int getUniqueIpCount(ArrayList<LogEvent> events) {
        ArrayList<String> uniqueIps = new ArrayList<>();

        for (LogEvent event : events) {
            String ip = event.getIpAddress();
            if (!uniqueIps.contains(ip)) {
                uniqueIps.add(ip);
            }
        }

        return uniqueIps.size();
    }
}