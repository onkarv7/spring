package com.example.newdemo.impl;

import com.example.newdemo.NotificationService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

//@Primary
@Service
//@Qualifier("email")
public class EmailServiceImpl implements NotificationService {
    @Override
    public void send(String message) {
        System.out.println(" email sending..." + message);
    }
}
