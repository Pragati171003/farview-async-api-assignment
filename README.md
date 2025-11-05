# Farview Global - Asynchronous API Assignment

This project is a take-home assignment demonstrating the implementation of a concurrent, non-blocking REST API using Spring Boot.

## Objective

The primary objective is to create a REST endpoint that aggregates data from two simulated external microservices in parallel, showcasing a significant performance improvement over a sequential approach.

## Key Concepts Demonstrated

This project successfully implements all the required concepts:

-   **`@Async`:** Methods in the `AsyncService` are annotated with `@Async` to ensure they run on a separate thread pool.
-   **`CompletableFuture`:** Asynchronous methods return `CompletableFuture` to represent a future result.
-   **`CompletableFuture.allOf()`:** The main controller uses `allOf()` to wait for all parallel tasks to complete before combining the results.
-   **Thread Pool Configuration:** The `AsyncConfig.java` file defines a custom `ThreadPoolTaskExecutor` to manage the threads used for the async tasks, as is standard practice in a production environment.
-   **Exception Handling:** The controller uses a declarative `.exceptionally()` block to gracefully handle any failures from the async futures, ensuring the API is resilient.
-   **Performance Improvement:** The simulation proves the concurrent approach. The total response time is dictated by the longest individual task (~3 seconds), not the sum of all tasks (~5 seconds).

## How to Run

1.  Clone this repository.
2.  Open the project in any Java IDE (Eclipse, IntelliJ, VS Code).
3.  Run the `AsyncApiApplication.java` file as a Java Application. The server will start on port 8080.
4.  Access the endpoint in your browser or via a tool like Postman:
    ```
    http://localhost:8080/fetchData
    ```

## Proof of Performance

When the endpoint is hit, the console log will display the total time taken for the operation. This time will be approximately **3000ms**, which is the duration of the longest simulated task (`fetchOrderHistory`). This is a clear demonstration of the performance gain compared to a sequential execution, which would have taken over **5000ms**.
