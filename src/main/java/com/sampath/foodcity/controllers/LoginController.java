package com.sampath.foodcity.controllers;

import com.sampath.foodcity.App;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {
    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;

    @FXML
    public void handleLogin(ActionEvent e) {
        try {
            Parent dashboard = FXMLLoader.load(getClass().getResource("/fxml/Dashboard.fxml"));
            App.setRoot(dashboard);
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }
}
