package ru.example.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(
        name = "task-api",
        url = "http://localhost:8080",
        configuration = FeignConfig.class
)
public interface TaskClient {


    // retry
    @GetMapping("/tasks/{taskId}")
    Task getTask(@PathVariable String taskId);

    // circuit breaker
    @PostMapping("/tasks")
    Task save(@RequestBody Task task);
}
