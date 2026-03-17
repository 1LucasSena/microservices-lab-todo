package com.lucassena.service_tasks;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableFeignClients
@EnableScheduling
public class ServiceTasksApplication {

	public static void main(String[] args) {
		SpringApplication.run(ServiceTasksApplication.class, args);
	}

}
