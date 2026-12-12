package com.example.minisiem;

import java.util.ArrayList;

public class BackendTest {
    public static void main(String[] args) {

        LogParser parser = new LogParser();
        ArrayList<LogEvent> logs = parser.readLogFile("server.log");

        LogAnalyzer analyzer = new LogAnalyzer();
        System.out.println("Total Logs: " + analyzer.getTotalLogs(logs));
        System.out.println("Unique IPs: " + analyzer.getUniqueIpCount(logs));
        System.out.println("Successful Logins: " + analyzer.getSuccessLoginCount(logs));
        System.out.println("Failed Logins: " + analyzer.getFailedLoginCount(logs));

        RuleEngine ruleEngine = new RuleEngine();
        ArrayList<SecurityAlert> alerts = ruleEngine.detectBruteForce(logs, 3);

        System.out.println("\n--- Security Alerts ---");
        for (SecurityAlert alert : alerts) {
            System.out.println(alert);
        }

        ReportExporter exporter = new ReportExporter();
        boolean exported = exporter.exportAlerts(alerts, "security_report.txt");
        System.out.println("\nReport Exported Successfully: " + exported);
    }
}