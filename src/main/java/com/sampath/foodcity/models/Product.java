package com.sampath.foodcity.models;
public class Product {
    private int id;
    private String name;
    private int quantity;
    private double unitPrice;

    public Product() {}
    public Product(int id, String name, int quantity, double unitPrice) {
        this.id = id; this.name = name; this.quantity = quantity; this.unitPrice = unitPrice;
    }
    public int getId(){return id;} public void setId(int id){this.id=id;}
    public String getName(){return name;} public void setName(String name){this.name=name;}
    public int getQuantity(){return quantity;} public void setQuantity(int q){this.quantity=q;}
    public double getUnitPrice(){return unitPrice;} public void setUnitPrice(double p){this.unitPrice=p;}
}
