package com.planemanagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PlaneManagementApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(PlaneManagementApplication.class, args);
        System.out.println("\n===========================================");
        System.out.println("Plane Management Backend is running!");
        System.out.println("API available at: http://localhost:8080/api");
        System.out.println("===========================================\n");
    }
}

