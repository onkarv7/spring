package com.example.newdemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
public class NewdemoApplication implements CommandLineRunner {

	//	@Autowired
    //    NotificationService notificationService;
	// constructor level dependency
	// when final it cannot be modified further

//	final NotificationService notificationService;

//	public NewdemoApplication(@Qualifier("email") NotificationService notificationService) {
//		this.notificationService = notificationService;
//	}
//	public NewdemoApplication(@Qualifier("email") NotificationService notificationService) {
//		this.notificationService = notificationService;
//	}

	//when we want both the beans impl tobe injected at same time we need to use hashmap

	@Autowired
    Map<String , NotificationService> notificationMap = new HashMap<>();



	public static void main(String[] args) {
		SpringApplication.run(NewdemoApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

//		notificationService.send("hello world");

		for( var notificationServiceEntry : notificationMap.entrySet()) {
			System.out.println(notificationServiceEntry.getKey() + " : " + notificationServiceEntry.getValue());
			notificationServiceEntry.getValue().send("Hello World ji");
		}


	}
}
