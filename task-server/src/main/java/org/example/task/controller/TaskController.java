package org.example.task.controller;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.example.task.dto.Task;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/tasks")
public class TaskController {
    private volatile int n = 1;

    @GetMapping("/{taskId}")
    public Task testRetry(@PathVariable String taskId) {
        try {
            if (n % 2 == 0) {
                Thread.sleep(5_000);
            }
            n++;
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return new Task("test", "test");
    }

    @CircuitBreaker(name = "test", fallbackMethod = "badResponse")
    @PostMapping
    public Task save(@RequestBody Task task) {
        n++;
        if (n % 2 == 0) {
            throw new RuntimeException("for curcuit breaker");
        }
        return new Task("ok", "test");
    }

    public Task badResponse(Throwable t) {
        return new Task("curcuit breaker", "aaa");
    }
}
