package com.omer.evcharging;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EvchargingApplication {

	public static void main(String[] args)
    {
        System.out.println("Starting EvchargingApplication");
		SpringApplication.run(EvchargingApplication.class, args);
        System.out.println("EvchargingApplication started");
	}

}
