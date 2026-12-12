# Server Log Analyzer and Brute-Force Detection System (Mini-SIEM)

**Course:** Object-Oriented Programming (CSE 63A)  
**Submitted By:** Fahad Ahmed Chowdhury  
**Student ID:** 251-115-042  

## Overview
A standalone Java and JavaFX desktop application that reads server authentication log files (`.log` / `.txt`), parses login events, detects potential brute-force IP addresses based on failed login thresholds, and exports alert summaries to a local text report.

## Project Structure
* `LogEvent.java` — Model class representing a single parsed log entry (timestamp, IP address, login status).
* `SecurityAlert.java` — Model class representing a flagged brute-force alert and its severity level (`HIGH` / `CRITICAL`).
* `LogParser.java` — Reads log files line-by-line using `BufferedReader` and parses valid comma-separated lines into `LogEvent` objects.
* `RuleEngine.java` — Uses a `HashMap` to count failed login attempts per IP and generates `SecurityAlert` objects when the threshold is reached.
* `LogAnalyzer.java` — Aggregates dashboard summary metrics (total logs, unique IPs, successful logins, failed logins).
* `ReportExporter.java` — Writes triggered alerts to `security_report.txt` using `BufferedWriter`.
* `DashboardController.java` & `dashboard.fxml` — JavaFX MVC controller and layout for the interactive dashboard.
* `HelloApplication.java` & `Launcher.java` — JavaFX application entry point.
* `BackendTest.java` — Console verification runner for backend parsing and alert detection.

## How to Run
1. Open the project folder in **IntelliJ IDEA** as a Maven project (**JDK 21**).
2. Allow Maven to download the JavaFX dependencies defined in `pom.xml`.
3. Run `Launcher.java` (or run `mvn javafx:run` in the terminal) and click **Load server.log** or **Browse Log File...** to analyze logs.
