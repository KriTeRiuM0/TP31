package com.lab.microservices.messagingconsumer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Consumer application entry point.
 * 
 * @author Soufiane Aboualam
 */
@SpringBootApplication
public class MessagingConsumerApplication {
    public static void main(String[] args) {
        SpringApplication.run(MessagingConsumerApplication.class, args);
    }
}
