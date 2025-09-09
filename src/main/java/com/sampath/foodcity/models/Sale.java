package com.sampath.foodcity.models;
import java.time.LocalDate;
public class Sale {
    private int id;
    private int customerId;
    private int productId;
    private int quantity;
    private double pricePerUnit;
    private LocalDate date;
    private double totalPrice;
}
