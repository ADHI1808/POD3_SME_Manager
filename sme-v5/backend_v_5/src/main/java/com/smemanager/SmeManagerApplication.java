package com.smemanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class SmeManagerApplication {

    public static void main(String[] args) {
        SpringApplication.run(SmeManagerApplication.class, args);
    }
}
