package com.example.minisiem;

public class SecurityAlert {

    private String alertType;
    private String offendingIp;
    private int failedAttempts;
    private String severity;

    public SecurityAlert(String alertType, String offendingIp, int failedAttempts, String severity) {
        this.alertType = alertType;
        this.offendingIp = offendingIp;
        this.failedAttempts = failedAttempts;
        this.severity = severity;
    }

    public String getAlertType() {
        return alertType;
    }

    public String getOffendingIp() {
        return offendingIp;
    }

    public int getFailedAttempts() {
        return failedAttempts;
    }

    public String getSeverity() {
        return severity;
    }

    @Override
    public String toString() {
        return "[" + severity + "] " + alertType + " -> IP: " + offendingIp
                + " (" + failedAttempts + " failed attempts)";
    }
}