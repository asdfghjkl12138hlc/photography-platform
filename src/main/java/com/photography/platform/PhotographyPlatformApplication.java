package com.photography.platform;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.photography.platform")
public class PhotographyPlatformApplication {

    public static void main(String[] args) {
        SpringApplication.run(PhotographyPlatformApplication.class, args);
    }

}