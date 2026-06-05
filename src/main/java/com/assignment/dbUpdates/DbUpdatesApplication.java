package com.assignment.dbUpdates;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class DbUpdatesApplication {

	public static void main(String[] args) {
		SpringApplication.run(DbUpdatesApplication.class, args);
	}

}
