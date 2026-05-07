package com.shopease.model;

public class ProductSize {
    private int id;
    private int productId;
    private String shoeSize;
    private int stock;

    public ProductSize() {}

    public ProductSize(int id, int productId, String shoeSize, int stock) {
        this.id = id;
        this.productId = productId;
        this.shoeSize = shoeSize;
        this.stock = stock;
    }

    public boolean isAvailable() {
        return stock > 0;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }

    public String getShoeSize() { return shoeSize; }
    public void setShoeSize(String shoeSize) { this.shoeSize = shoeSize; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
}