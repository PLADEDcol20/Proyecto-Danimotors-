package com.danimotors;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DanimotorsApplication {
    public static void main(String[] args) {
        SpringApplication.run(DanimotorsApplication.class, args);
        System.out.println("✅ Danimotors ejecutándose en http://localhost:8080");
    }
}