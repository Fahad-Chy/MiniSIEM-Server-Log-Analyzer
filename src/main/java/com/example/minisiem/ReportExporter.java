package com.example.minisiem;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class ReportExporter {

    public boolean exportAlerts(ArrayList<SecurityAlert> alerts, String filePath) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writer.write("=== MINI-SIEM SECURITY ALERT REPORT ===");
            writer.newLine();
            writer.write("Total Alerts Detected: " + alerts.size());
            writer.newLine();
            writer.write("---------------------------------------");
            writer.newLine();

            if (alerts.isEmpty()) {
                writer.write("No brute-force threats detected.");
                writer.newLine();
            } else {
                for (SecurityAlert alert : alerts) {
                    writer.write(alert.toString());
                    writer.newLine();
                }
            }

            return true;
        } catch (IOException e) {
            System.out.println("Error exporting report: " + e.getMessage());
            return false;
        }
    }
}