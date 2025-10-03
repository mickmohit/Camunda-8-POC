package com.example.demo;

import io.camunda.zeebe.client.ZeebeClient;
import io.camunda.zeebe.spring.client.annotation.Deployment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import java.lang.module.Configuration;

//@EnableZeebeClient
//@Deployment(resources = "classpath:demoProcess.bpmn") for sinlge file
@Deployment(resources = "classpath*:/process/**/*.bpmn")
@SpringBootApplication
public class CamundaApplication {

	public static void main(String[] args) {

		ConfigurableApplicationContext context = SpringApplication.run(CamundaApplication.class, args);
		startProcessInstances(context.getBean(ZeebeClient.class));
	}

	private static void startProcessInstances(ZeebeClient zeebeClientBean) {
		System.out.print("Start process instances...");
		for(int i=0; i<50; i++)
		{
			zeebeClientBean.newCreateInstanceCommand()
					.bpmnProcessId("rest-async")
					.latestVersion()
					.send()
					.join(); //non-blocking code
		}
	}

}
