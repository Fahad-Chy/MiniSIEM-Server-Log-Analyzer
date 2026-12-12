package com.example.minisiem;

import java.util.ArrayList;
import java.util.HashMap;

public class RuleEngine {

    public ArrayList<SecurityAlert> detectBruteForce(ArrayList<LogEvent> events, int threshold) {
        HashMap<String, Integer> failedCounts = new HashMap<>();

        // Step 1: Count LOGIN_FAILED events for each IP address
        for (LogEvent event : events) {
            if (event.getStatus().equalsIgnoreCase("LOGIN_FAILED")) {
                String ip = event.getIpAddress();

                if (failedCounts.containsKey(ip)) {
                    int currentCount = failedCounts.get(ip);
                    failedCounts.put(ip, currentCount + 1);
                } else {
                    failedCounts.put(ip, 1);
                }
            }
        }

        ArrayList<SecurityAlert> alerts = new ArrayList<>();

        for (String ip : failedCounts.keySet()) {
            int count = failedCounts.get(ip);

            if (count >= threshold) {
                String severity = "HIGH";
                if (count >= 5) {
                    severity = "CRITICAL";
                }

                SecurityAlert alert = new SecurityAlert("Brute-Force Attack", ip, count, severity);
                alerts.add(alert);
            }
        }

        return alerts;
    }
}