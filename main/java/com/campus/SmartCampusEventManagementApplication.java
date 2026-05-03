package com.campus;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class SmartCampusEventManagementApplication {
    public static void main(String[] args) {
        SpringApplication.run(SmartCampusEventManagementApplication.class, args);
    }
}
