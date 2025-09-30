package com.example.demo.controller;

import io.camunda.zeebe.client.ZeebeClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ServerWebExchange;

import java.util.HashMap;

@RestController
public class CustomerOnboardingRestController {

    @Autowired
    private ZeebeClient client;

    @Value("${recipient.demo.email}")
    private String recipientDemoEmail;

    @PutMapping("/customer")
    public ResponseEntity<CustomerOnboardingResponse> onboardCustomerMapping() {
        onboardCustomer();
        return ResponseEntity.status(HttpStatus.ACCEPTED).build();
    }

    public void onboardCustomer() {
        HashMap<String, Object> variables = new HashMap<String, Object>();
        variables.put("automaticProcessing", true);
        variables.put("someInput", "yeah");
        variables.put("customerName", "Mohit Singh Darmwal");
        variables.put("customerEmail", recipientDemoEmail);

        client.newCreateInstanceCommand() //
                .bpmnProcessId("customer-onboarding") //
                .latestVersion() //
                .variables(variables) //
                .send().join();
    }

    public static class CustomerOnboardingResponse {
    }
}
