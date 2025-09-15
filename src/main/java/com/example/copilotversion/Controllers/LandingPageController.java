package com.example.copilotversion.Controllers;

import com.example.copilotversion.SceneManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;

public class LandingPageController {

    @FXML
    private void login(ActionEvent event) {
        SceneManager.switchTo("login.fxml");
    }

    @FXML
    private void signUp(ActionEvent event) {
        SceneManager.switchTo("signup.fxml");
    }
}
