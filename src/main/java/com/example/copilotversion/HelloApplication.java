package com.example.copilotversion;

import javafx.application.Application;
import javafx.stage.Stage;

public class HelloApplication extends Application {
    @Override
    public void start(Stage primaryStage) {
        SceneManager.setStage(primaryStage);
        SceneManager.switchTo("landingpage.fxml"); // must match exact filename
    }

    public static void main(String[] args) {
        launch(args);
    }
}
