package com.example.demo.service;

import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class SampleService {

    public void processService(Map<String, Object> variablesAsMap){
        System.out.println("Service processed for the data: "+variablesAsMap);
    }

}

