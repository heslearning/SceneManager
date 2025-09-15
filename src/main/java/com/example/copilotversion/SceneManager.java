package com.example.copilotversion;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class SceneManager {
    private static Stage stage;

    public static void setStage(Stage s) {
        stage = s;
    }

    public static void switchTo(String fxmlFile) {
        try {
            // adjust the resource path to match your actual folder structure
            Parent root = FXMLLoader.load(
                    Objects.requireNonNull(SceneManager.class.getResource(
                            "/com/example/copilotversion/" + fxmlFile
                    ))
            );
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
