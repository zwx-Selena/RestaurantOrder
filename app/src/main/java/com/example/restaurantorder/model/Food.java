package com.example.restaurantorder.model;

public class Food {
    private int id;
    private String name;
    private String description;
    private double price;
    private int imageResId;
    private int count;
    private int restaurantId; // 新增：所属餐馆ID

    // 新的构造函数（6个参数）
    public Food(int id, String name, String description, double price, int imageResId, int restaurantId) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.imageResId = imageResId;
        this.restaurantId = restaurantId;
        this.count = 0;
    }

    // 新增：获取所属餐馆ID
    public int getRestaurantId() {
        return restaurantId;
    }

    // 以下是原来的get/set方法
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getImageResId() {
        return imageResId;
    }

    public void setImageResId(int imageResId) {
        this.imageResId = imageResId;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }
}