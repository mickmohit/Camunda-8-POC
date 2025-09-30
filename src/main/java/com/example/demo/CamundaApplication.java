package com.example.demo;

import io.camunda.zeebe.spring.client.annotation.Deployment;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

//@EnableZeebeClient
//@Deployment(resources = "classpath:demoProcess.bpmn") for sinlge file
@Deployment(resources = "classpath*:/process/**/*.bpmn")
@SpringBootApplication
public class CamundaApplication {

	public static void main(String[] args) {
		SpringApplication.run(CamundaApplication.class, args);
	}

}
