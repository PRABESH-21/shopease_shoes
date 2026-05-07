package com.shopease.model;

import java.sql.Timestamp;

public class Cart {
    private int id;
    private int userId;
    private int productId;
    private int sizeId;
    private int quantity;
    private Timestamp addedAt;

    private String productName;
    private String productImage;
    private String shoeSize;
    private double price;
    private Double discountPrice;

    public Cart() {}

    public double getUnitPrice() {
        return discountPrice != null && discountPrice > 0 ? discountPrice : price;
    }

    public double getSubtotal() {
        return getUnitPrice() * quantity;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }

    public int getSizeId() { return sizeId; }
    public void setSizeId(int sizeId) { this.sizeId = sizeId; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public Timestamp getAddedAt() { return addedAt; }
    public void setAddedAt(Timestamp addedAt) { this.addedAt = addedAt; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public String getProductImage() { return productImage; }
    public void setProductImage(String productImage) { this.productImage = productImage; }

    public String getShoeSize() { return shoeSize; }
    public void setShoeSize(String shoeSize) { this.shoeSize = shoeSize; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public Double getDiscountPrice() { return discountPrice; }
    public void setDiscountPrice(Double discountPrice) { this.discountPrice = discountPrice; }
}