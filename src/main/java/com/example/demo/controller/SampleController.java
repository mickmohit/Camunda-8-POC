package com.example.demo.controller;

import io.camunda.zeebe.client.ZeebeClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class SampleController {

    @Autowired
    private ZeebeClient zeebeClient;

    @GetMapping
    public String onBoard(){
        //this is for work in insecure client else we need to provide certs
        final ZeebeClient client = ZeebeClient.newClientBuilder().usePlaintext().build();
        client.newActivateJobsCommand().jobType("Test");
        return "Success";
    }

    @GetMapping("start")
    public String getName(){
        Map<String,String> variables = Map.of("camunda 8", "POC going on");
        zeebeClient.newCreateInstanceCommand()
                .bpmnProcessId("camunda-8-tutorial")
                .latestVersion()
                .variables(variables).send()
                .join();
        return "Camunda 8 has started!";
    }

    @GetMapping("start1")
    public String getName1() {
     return "Hello";
    }

    @GetMapping("executeTask")
    public String getTask(){
        Map<String,String> variables = Map.of("task1","task1");
        zeebeClient.newCreateInstanceCommand()
                .bpmnProcessId("service-flow")
                .latestVersion()
                .send()
                .join();
        return "Executed Camunda BPMN";
    }

}
