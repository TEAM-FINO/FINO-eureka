package com.example.finoeureka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class FinoEurekaApplication {

    public static void main(String[] args) {
        SpringApplication.run(FinoEurekaApplication.class, args);
    }

}
