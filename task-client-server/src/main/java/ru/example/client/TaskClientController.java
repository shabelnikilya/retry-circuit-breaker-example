package ru.example.client;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/tasks/client")
@RequiredArgsConstructor
public class TaskClientController {

    private final TaskClient client;


    @GetMapping("/retry")
    public void runTask() {
        var rsl = client.getTask(UUID.randomUUID().toString());

        System.out.println("Корректный ответ: " + rsl);
    }

    @GetMapping("/circuit-breaker")
    public void run() {
        var rsl = client.save(new Task("111", "22222"));

        System.out.println("Корректный ответ: " + rsl);
    }
}
