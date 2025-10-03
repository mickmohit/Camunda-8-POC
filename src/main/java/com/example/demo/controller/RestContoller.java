package com.example.demo.controller;

import io.camunda.zeebe.client.ZeebeClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class RestContoller {

    @Autowired
    private ZeebeClient zeebeClient;

//    @GetMapping("executeTask")
//    public String getTask(){
//        Map<String,String> variables = Map.of("task1","task1");
//        zeebeClient.newCreateInstanceCommand()
//                .bpmnProcessId("service-flow")
//                .latestVersion()
//                .send()
//                .join();
//        return "Executed Camunda BPMN";
//    }
}
