package com.farview.asyncapi.dto;

import java.util.List;

public class Order {
    private int orderId;
    private int userId;
    private List<String> products;
    
    public Order() {
    }

    public Order(int orderId, int userId, List<String> products) {
        this.orderId = orderId;
        this.userId = userId;
        this.products = products;
    }

    public int getOrderId() {
        return orderId;
    }

    public int getUserId() {
        return userId;
    }

    public List<String> getProducts() {
        return products;
    }
    
    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public void setProducts(List<String> products) {
        this.products = products;
    }
}