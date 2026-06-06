package com.example.restaurantorder.model;

import java.util.List;

public class Restaurant {
    private int id;
    private String name;
    private String description;
    private float rating;
    private int monthlySales;
    private String deliveryTime;
    private int imageResId;
    private List<Food> foodList;

    public Restaurant(int id, String name, String description, float rating, int monthlySales, String deliveryTime, int imageResId, List<Food> foodList) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.rating = rating;
        // 可选：添加负数校验
        if (monthlySales < 0) {
            throw new IllegalArgumentException("月销售额不能为负数");
        }
        this.monthlySales = monthlySales;
        this.deliveryTime = deliveryTime;
        this.imageResId = imageResId;
        this.foodList = foodList;
    }

    // Getter和Setter（已修正命名）
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public float getRating() { return rating; }
    public void setRating(float rating) { this.rating = rating; }
    // 修正后的getter和setter
    public int getMonthlySales() { return monthlySales; }
    public void setMonthlySales(int monthlySales) {
        // 可选：添加负数校验
        if (monthlySales >= 0) {
            this.monthlySales = monthlySales;
        }
    }
    public String getDeliveryTime() { return deliveryTime; }
    public void setDeliveryTime(String deliveryTime) { this.deliveryTime = deliveryTime; }
    public int getImageResId() { return imageResId; }
    public void setImageResId(int imageResId) { this.imageResId = imageResId; }
    public List<Food> getFoodList() { return foodList; }
    public void setFoodList(List<Food> foodList) { this.foodList = foodList; }

    // 新增的核心方法：解决Cannot resolve method错误
    public void addMonthlySales(int money) {
        if (money > 0) { // 只允许添加正数销售额
            this.monthlySales += money;
        }
    }
}