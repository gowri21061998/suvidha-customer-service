package com.suvidha.erp.customermaster;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class CustomerMasterServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(CustomerMasterServiceApplication.class, args);
	}

}
