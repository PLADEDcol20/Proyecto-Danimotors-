package com.danimotors;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DanimotorsApplication {

    public static void main(String[] args) {
        SpringApplication.run(DanimotorsApplication.class, args);
        System.out.println("=========================================");
        System.out.println("DANIMOTORS APLICACION INICIADA CORRECTAMENTE");
        System.out.println("URL: http://localhost:8095");
        System.out.println("H2 Console: http://localhost:8095/h2-console");
        System.out.println("API Motos: http://localhost:8095/api/motos");
        System.out.println("=========================================");
    }
}