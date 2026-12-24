package com.coffeshop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CoffeshopBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(CoffeshopBackendApplication.class, args);
		System.out.println("✅ Coffeshop Backend démarré sur http://localhost:8080");
	}

}
