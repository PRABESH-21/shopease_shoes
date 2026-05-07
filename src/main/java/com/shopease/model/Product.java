package com.shopease.model;

import java.sql.Timestamp;

public class Product {
    private int id;
    private String name;
    private String description;
    private double price;
    private Double discountPrice;
    private int brandId;
    private int categoryId;
    private String brandName;
    private String categoryName;
    private String gender;
    private String shoeType;
    private String color;
    private String material;
    private String mainImage;
    private boolean featured;
    private boolean newArrival;
    private boolean bestSeller;
    private String status;
    private Timestamp createdAt;

    public Product() {}

    public Product(int id, String name, String description, double price, Double discountPrice,
                   int brandId, int categoryId, String gender, String shoeType, String color,
                   String material, String mainImage, boolean featured, boolean newArrival,
                   boolean bestSeller, String status, Timestamp createdAt) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.discountPrice = discountPrice;
        this.brandId = brandId;
        this.categoryId = categoryId;
        this.gender = gender;
        this.shoeType = shoeType;
        this.color = color;
        this.material = material;
        this.mainImage = mainImage;
        this.featured = featured;
        this.newArrival = newArrival;
        this.bestSeller = bestSeller;
        this.status = status;
        this.createdAt = createdAt;
    }

    public double getSellingPrice() {
        return discountPrice != null && discountPrice > 0 ? discountPrice : price;
    }

    public boolean hasDiscount() {
        return discountPrice != null && discountPrice > 0 && discountPrice < price;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public Double getDiscountPrice() { return discountPrice; }
    public void setDiscountPrice(Double discountPrice) { this.discountPrice = discountPrice; }

    public int getBrandId() { return brandId; }
    public void setBrandId(int brandId) { this.brandId = brandId; }

    public int getCategoryId() { return categoryId; }
    public void setCategoryId(int categoryId) { this.categoryId = categoryId; }

    public String getBrandName() { return brandName; }
    public void setBrandName(String brandName) { this.brandName = brandName; }

    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getShoeType() { return shoeType; }
    public void setShoeType(String shoeType) { this.shoeType = shoeType; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public String getMaterial() { return material; }
    public void setMaterial(String material) { this.material = material; }

    public String getMainImage() { return mainImage; }
    public void setMainImage(String mainImage) { this.mainImage = mainImage; }

    public boolean isFeatured() { return featured; }
    public void setFeatured(boolean featured) { this.featured = featured; }

    public boolean isNewArrival() { return newArrival; }
    public void setNewArrival(boolean newArrival) { this.newArrival = newArrival; }

    public boolean isBestSeller() { return bestSeller; }
    public void setBestSeller(boolean bestSeller) { this.bestSeller = bestSeller; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
}