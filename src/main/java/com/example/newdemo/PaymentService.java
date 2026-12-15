package com.example.newdemo;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class PaymentService {
    public void pay(){
        System.out.println("pay..");
    }


    // bean created > Dependency injected > Bean intialized > Bean used > Bean Destroyed

    // run between bean is used and bean intialized after injected
    @PostConstruct
    public void init(){
        System.out.println("init");
    }
    // run before bean is destroyed
    @PreDestroy
    public void destroy(){
        System.out.println("destroy");
    }
}
