package com.Bank.PaymentCreditService;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class PaymentCreditServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(PaymentCreditServiceApplication.class, args);
	}

}
