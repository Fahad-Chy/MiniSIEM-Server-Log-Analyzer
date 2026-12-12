package com.example.minisiem;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.FileChooser;

import java.io.File;
import java.util.ArrayList;

public class DashboardController {

    @FXML private Label totalLogsLabel;
    @FXML private Label uniqueIpsLabel;
    @FXML private Label successLogsLabel;
    @FXML private Label failedLogsLabel;
    @FXML private Label alertCountLabel;
    @FXML private Label statusMessageLabel;

    @FXML private TableView<LogEvent> logTable;
    @FXML private TableColumn<LogEvent, String> timestampCol;
    @FXML private TableColumn<LogEvent, String> ipCol;
    @FXML private TableColumn<LogEvent, String> statusCol;

    @FXML private ListView<String> alertListView;

    private LogParser parser = new LogParser();
    private LogAnalyzer analyzer = new LogAnalyzer();
    private RuleEngine ruleEngine = new RuleEngine();
    private ReportExporter exporter = new ReportExporter();

    private ArrayList<SecurityAlert> currentAlerts = new ArrayList<>();

    @FXML
    public void initialize() {
        // Link TableView columns to LogEvent getter names
        timestampCol.setCellValueFactory(new PropertyValueFactory<>("timestamp"));
        ipCol.setCellValueFactory(new PropertyValueFactory<>("ipAddress"));
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
    }

    @FXML
    protected void onLoadDefaultLog() {
        analyzeFile("server.log");
    }

    @FXML
    protected void onOpenLogFile() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Server Log File");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Log & Text Files", "*.log", "*.txt")
        );

        File selectedFile = fileChooser.showOpenDialog(logTable.getScene().getWindow());
        if (selectedFile != null) {
            analyzeFile(selectedFile.getAbsolutePath());
        }
    }

    @FXML
    protected void onExportReport() {
        if (currentAlerts.isEmpty()) {
            statusMessageLabel.setText("Status: No alerts to export. Load a log file first.");
            return;
        }

        boolean saved = exporter.exportAlerts(currentAlerts, "security_report.txt");
        if (saved) {
            statusMessageLabel.setText("Status: Report saved to security_report.txt");
        } else {
            statusMessageLabel.setText("Status: Failed to export security report.");
        }
    }

    private void analyzeFile(String filePath) {

        ArrayList<LogEvent> logs = parser.readLogFile(filePath);
        ObservableList<LogEvent> tableData = FXCollections.observableArrayList(logs);
        logTable.setItems(tableData);

        totalLogsLabel.setText("Total Logs: " + analyzer.getTotalLogs(logs));
        uniqueIpsLabel.setText("Unique IPs: " + analyzer.getUniqueIpCount(logs));
        successLogsLabel.setText("Successful: " + analyzer.getSuccessLoginCount(logs));
        failedLogsLabel.setText("Failed: " + analyzer.getFailedLoginCount(logs));

        currentAlerts = ruleEngine.detectBruteForce(logs, 3);
        alertCountLabel.setText("Alerts: " + currentAlerts.size());

        ObservableList<String> alertStrings = FXCollections.observableArrayList();
        for (SecurityAlert alert : currentAlerts) {
            alertStrings.add(alert.toString());
        }
        alertListView.setItems(alertStrings);

        statusMessageLabel.setText("Status: Analyzed " + logs.size() + " valid log entries from " + filePath);
    }
}