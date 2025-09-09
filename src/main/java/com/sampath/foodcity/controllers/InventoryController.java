package com.sampath.foodcity.controllers;

import com.sampath.foodcity.dao.ProductDao;
import com.sampath.foodcity.dao.impl.ProductDaoImpl;
import com.sampath.foodcity.models.Product;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class InventoryController {
    @FXML private TableView<Product> table;
    @FXML private TableColumn<Product, Integer> colId;
    @FXML private TableColumn<Product, String> colName;
    @FXML private TableColumn<Product, Integer> colQty;
    @FXML private TableColumn<Product, Double> colPrice;
    @FXML private TextField searchField;

    private final ProductDao productDao = new ProductDaoImpl();
    private final ObservableList<Product> data = FXCollections.observableArrayList();

    @FXML public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colQty.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        colPrice.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
        refresh();
    }

    @FXML public void refresh() {
        data.setAll(productDao.findAll());
        table.setItems(data);
    }

    @FXML public void addProduct() {
        Product p = new Product(0, "New Item", 1, 0.0);
        productDao.save(p);
        refresh();
    }
}
