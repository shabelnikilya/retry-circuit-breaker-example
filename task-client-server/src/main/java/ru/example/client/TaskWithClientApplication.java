package ru.example.client;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class TaskWithClientApplication {

    public static void main(String[] args) {
        SpringApplication.run(TaskWithClientApplication.class, args);
    }
}
