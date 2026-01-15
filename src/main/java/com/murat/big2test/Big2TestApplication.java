package com.murat.big2test;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class Big2TestApplication {

    public static void main(String[] args) {
        SpringApplication.run(Big2TestApplication.class, args);
    }

}
