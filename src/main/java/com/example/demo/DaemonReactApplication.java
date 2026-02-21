package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DaemonReactApplication {

	public static void main(String[] args) {
		SpringApplication.run(DaemonReactApplication.class, args);
		
		System.out.print("Daemon Test");
	}

}
