module com.example.minisiem {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.example.minisiem to javafx.fxml, javafx.base;
    exports com.example.minisiem;
}