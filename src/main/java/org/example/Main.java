package org.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = {"org.example", "controller", "service", "repository", "exception", "entity"})
@EntityScan(basePackages = "entity")
@EnableJpaRepositories(basePackages = "repository")
public class Main {
    public static void main(String[] args) {

        SpringApplication.run(Main.class, args);
    }
}
