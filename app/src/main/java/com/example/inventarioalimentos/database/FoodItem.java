package com.example.inventarioalimentos.database;

public class FoodItem {
    private long id;
    private String name;
    private int quantity;
    private String expirationDate;
    private String category;

    public FoodItem(long id, String name, int quantity, String expirationDate, String category) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.expirationDate = expirationDate;
        this.category = category;
    }

    public FoodItem(String name, int quantity, String expirationDate, String category) {
        this(-1, name, quantity, expirationDate, category);
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(String expirationDate) {
        this.expirationDate = expirationDate;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}
