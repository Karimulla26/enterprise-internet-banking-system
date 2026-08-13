package com.banking.enterprise;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class EnterpriseBankingApplication {

    public static void main(String[] args) {
        SpringApplication.run(EnterpriseBankingApplication.class, args);
    }
}
