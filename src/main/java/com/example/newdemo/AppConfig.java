package com.example.newdemo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    // need to create constructure for bean
    public PaymentService paymentService() {
        return new PaymentService();
    }
}
