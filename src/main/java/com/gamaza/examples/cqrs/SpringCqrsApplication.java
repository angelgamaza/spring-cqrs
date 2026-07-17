package com.gamaza.examples.cqrs;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.elasticsearch.repository.config.EnableElasticsearchRepositories;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.scheduling.annotation.EnableAsync;

@EnableAsync
@EnableJpaRepositories(basePackages = "com.gamaza.examples.cqrs.command.repository")
@EnableElasticsearchRepositories(basePackages = "com.gamaza.examples.cqrs.query.repository")
@SpringBootApplication
public class SpringCqrsApplication {

    static void main(String[] args) {
        SpringApplication.run(SpringCqrsApplication.class, args);
    }

}
