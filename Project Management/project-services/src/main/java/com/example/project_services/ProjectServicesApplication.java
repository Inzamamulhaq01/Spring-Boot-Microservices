package com.example.project_services;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class ProjectServicesApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProjectServicesApplication.class, args);
	}

}
