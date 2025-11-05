package com.farview.asyncapi.dto;

import java.util.List;

public class CombinedData {
    private User user;
    private List<Order> orders;

    public CombinedData() {
    }
    
    public CombinedData(User user, List<Order> orders) {
        this.user = user;
        this.orders = orders;
    }

    public User getUser() {
        return user;
    }

    public List<Order> getOrders() {
        return orders;
    }
    
    public void setUser(User user) {
        this.user = user;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }
}