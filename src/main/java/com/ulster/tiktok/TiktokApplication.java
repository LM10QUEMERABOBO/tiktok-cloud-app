package com.ulster.tiktok;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class TiktokApplication {
    public static void main(String[] args) {
        SpringApplication.run(TiktokApplication.class, args);
    }
}
