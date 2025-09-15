module com.example.copilotversion {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.copilotversion to javafx.fxml;
    exports com.example.copilotversion;


    // this is the key line: allow reflection for FXML
    opens com.example.copilotversion.Controllers to javafx.fxml;


    exports com.example.copilotversion.Controllers;
}