package com.example.minisiem;

public class LogEvent {

    private String timestamp;
    private String ipAddress;
    private String status;

    public LogEvent(String timestamp, String ipAddress, String status) {
        this.timestamp = timestamp;
        this.ipAddress = ipAddress;
        this.status = status;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public String getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return "[" + timestamp + "] IP: " + ipAddress + " | Status: " + status;
    }
}