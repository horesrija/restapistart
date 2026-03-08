package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RestapistartApplication {

	public static void main(String[] args) {

		SpringApplication.run(RestapistartApplication.class, args);
	    IO.println("SPRING BOOT  THREADS"+Thread.currentThread().getName());
	}

}
