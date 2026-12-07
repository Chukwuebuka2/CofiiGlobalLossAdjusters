package com.CofiiGlobal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class CofiiFinanaceManagerApplication {

	public static void main(String[] args) {
		SpringApplication.run(CofiiFinanaceManagerApplication.class, args);
	}

}
