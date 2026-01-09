package com.example.Kafka.Mini.project;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.example")
public class KafkaMiniProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(KafkaMiniProjectApplication.class, args);
	}

}
