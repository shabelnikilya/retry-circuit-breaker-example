package ru.example.client;

import feign.Retryer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration("ru.example.client.FeignConfig")
public class FeignConfig {


    @Bean
    public Retryer retryer() {
        return new CustomRetry(1000, 5000, 10);
    }
}
