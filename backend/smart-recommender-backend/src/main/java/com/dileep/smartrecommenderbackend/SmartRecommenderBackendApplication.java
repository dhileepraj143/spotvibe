package com.dileep.smartrecommenderbackend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.dileep.smartrecommenderbackend")
public class SmartRecommenderBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(SmartRecommenderBackendApplication.class, args);
    }
}