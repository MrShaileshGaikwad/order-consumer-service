package com.kafka.orderconsumer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@EnableKafka
@SpringBootApplication
public class OrderConsumerServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(OrderConsumerServiceApplication.class, args);
	}

}
