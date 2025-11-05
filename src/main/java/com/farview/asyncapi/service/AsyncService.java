package com.farview.asyncapi.service;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.farview.asyncapi.dto.Order;
import com.farview.asyncapi.dto.User;

@Service
public class AsyncService {
    @Async("taskExecutor")
    public CompletableFuture<User> fetchUserDetails() throws InterruptedException {
        System.out.println("Fetching user details... Thread: " + Thread.currentThread().getName());
        Thread.sleep(2000L);
        
        User user = new User();
        user.setId(1);
        user.setName("Pragathi K");
        user.setEmail("pragathi.k@example.com");

        System.out.println("User details fetched.");
        return CompletableFuture.completedFuture(user);
    }

    @Async("taskExecutor")
    public CompletableFuture<List<Order>> fetchOrderHistory() throws InterruptedException {
        System.out.println("Fetching order history... Thread: " + Thread.currentThread().getName());
        Thread.sleep(3000L); 

        List<Order> orders = List.of(
            new Order(101, 1, List.of("Product A", "Product B")),
            new Order(102, 1, List.of("Product C"))
        );

        System.out.println("Order history fetched.");
        return CompletableFuture.completedFuture(orders);
    }
}