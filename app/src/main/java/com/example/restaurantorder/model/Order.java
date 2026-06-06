package com.example.restaurantorder.model;

import java.util.List;

public class Order {
    private String orderId;
    private List<Food> foodList;
    private double totalPrice;
    private String createTime;
    private String status;
    private int restaurantId;      // 新增：餐馆ID
    private String restaurantName; // 新增：餐馆名称

    public Order(String orderId, List<Food> foodList, double totalPrice, String createTime, String status) {
        this.orderId = orderId;
        this.foodList = foodList;
        this.totalPrice = totalPrice;
        this.createTime = createTime;
        this.status = status;
        this.restaurantId = 0;
        this.restaurantName = "";
    }

    // 新增：带餐馆信息的构造函数
    public Order(String orderId, List<Food> foodList, double totalPrice, String createTime, String status, int restaurantId, String restaurantName) {
        this.orderId = orderId;
        this.foodList = foodList;
        this.totalPrice = totalPrice;
        this.createTime = createTime;
        this.status = status;
        this.restaurantId = restaurantId;
        this.restaurantName = restaurantName;
    }

    // Getter和Setter
    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }
    public List<Food> getFoodList() { return foodList; }
    public void setFoodList(List<Food> foodList) { this.foodList = foodList; }
    public double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }
    public String getCreateTime() { return createTime; }
    public void setCreateTime(String createTime) { this.createTime = createTime; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    // 新增：餐馆信息的Getter和Setter
    public int getRestaurantId() { return restaurantId; }
    public void setRestaurantId(int restaurantId) { this.restaurantId = restaurantId; }
    public String getRestaurantName() { return restaurantName; }
    public void setRestaurantName(String restaurantName) { this.restaurantName = restaurantName; }
}