package com.noms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class NomsApplication {
    public static void main(String[] args) {
        SpringApplication.run(NomsApplication.class, args);
    }
}
