package com.example.newdemo.impl;

import com.example.newdemo.NotificationService;
import org.springframework.stereotype.Service;

@Service
public class SmsServiceImpl implements NotificationService {
    @Override
    public void send(String message) {
        System.out.println("Sms sending..." + message);
    }
}
