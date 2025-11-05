package com.farview.asyncapi.controller;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.farview.asyncapi.dto.CombinedData;
import com.farview.asyncapi.dto.Order;
import com.farview.asyncapi.dto.User;
import com.farview.asyncapi.service.AsyncService;

@RestController
public class DataController {

    @Autowired
    private AsyncService asyncService;

    @GetMapping("/fetchData")
    public CombinedData fetchData ()throws InterruptedException {
        System.out.println("Main request thread: " + Thread.currentThread().getName());
        long start = System.currentTimeMillis();

        CompletableFuture<User> userFuture = asyncService.fetchUserDetails();
        CompletableFuture<List<Order>> ordersFuture = asyncService.fetchOrderHistory();

        CombinedData result = CompletableFuture.allOf(userFuture, ordersFuture)
            .thenApply(v -> {
                User user = userFuture.join(); 
                List<Order> orders = ordersFuture.join();
                return new CombinedData(user, orders);
            })
            .exceptionally(ex -> {
                System.err.println("An exception occurred during async processing: " + ex.getMessage());
                return new CombinedData(null, Collections.emptyList());
            }).join(); 

        long end = System.currentTimeMillis();
        System.out.println("Total time taken: " + (end - start) + " ms");
        
        return result;
    }
}