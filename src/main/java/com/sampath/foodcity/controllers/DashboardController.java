package com.sampath.foodcity.controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.StackPane;

public class DashboardController {
    @FXML private StackPane contentArea;

    private void setContent(String fxml) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(fxml));
            contentArea.getChildren().setAll(root);
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    @FXML public void initialize() {
        setContent("/fxml/Inventory.fxml");
    }
    @FXML public void showSales() { setContent("/fxml/Sales.fxml"); }
    @FXML public void showInventory() { setContent("/fxml/Inventory.fxml"); }
    @FXML public void showEmployees() { setContent("/fxml/Employees.fxml"); }
    @FXML public void showReports() { setContent("/fxml/Reports.fxml"); }
}
