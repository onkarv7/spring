package com.example.newdemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class NewdemoApplication implements CommandLineRunner {

// be default we have singleton scope for bean where only one object created for class in lifecycle
	@Autowired
	PaymentService paymentService1;

	@Autowired
	PaymentService paymentService2;


	public static void main(String[] args) {
		SpringApplication.run(NewdemoApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		// create object instance and new object need ton create
		// to skip this process we need bean and DI

//		PaymentService paymentService = new PaymentService();
		System.out.println("paymentService1: " + paymentService1.hashCode());
		System.out.println("paymentService2: " + paymentService2.hashCode());

		paymentService1.pay();
		paymentService2.pay();

	}
}
