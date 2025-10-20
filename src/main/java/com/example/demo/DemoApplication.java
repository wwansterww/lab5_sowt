package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = {
        "com.example.demo.controller",
        "com.example.demo.service",
        "com.example.demo.repo",
        "com.example.demo"
})
@EntityScan(basePackages = "com.example.demo.com.example.demo")
@EnableJpaRepositories(basePackages = "com.example.demo.repo")
public class DemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
}
