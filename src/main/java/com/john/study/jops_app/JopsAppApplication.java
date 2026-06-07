package com.john.study.jops_app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing(auditorAwareRef = "auditorAwareImpl")
public class JopsAppApplication {

    public static void main(String[] args) {
        SpringApplication.run(JopsAppApplication.class, args);
    }

}
