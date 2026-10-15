package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);

        System.out.println("Waypoint is using ConcurrentHashMap (db)");
        System.out.println("Waypoint is listening on http://localhost:8080");    }

}
