package com.example.demo.domain;

import com.example.demo.service.SampleService;
import io.camunda.zeebe.client.api.response.ActivatedJob;
import io.camunda.zeebe.client.api.worker.JobClient;
import io.camunda.zeebe.spring.client.annotation.JobWorker;
import io.camunda.zeebe.spring.client.annotation.Variable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class ProductOrder {

    @Autowired
    private SampleService sampleService;


//    @JobWorker(type = "serviceEval", autoComplete = true)
//    public void handleJobFoo(final JobClient client, final ActivatedJob job, @Variable String variable1) {
//        System.out.println("*** Service Task Execution 1 ***");
//        System.out.println(variable1);
//        String variable2 = (String)job.getVariablesAsMap().get("variable1");
//        System.out.println(variable2);
//
//    }

    @JobWorker(type = "serviceEval", autoComplete = true)
    public Map<String, Object> handleJobFoo(final ActivatedJob job, @Variable String variable1) {
        System.out.println("*** Service Task Execution 1 ***");
        System.out.println(variable1);
        Map<String, Object> variable = new HashMap<String, Object>();
        variable.put("variable2","100");
        sampleService.processService(job.getVariablesAsMap());
        return variable;

    }

    @JobWorker(type = "serviceEvalSecond")
    public void handleJobFooSecond(final JobClient client, final ActivatedJob job, @Variable String variable2) {
        System.out.println("*** Service Task Execution 2 ***");
        System.out.println(variable2);
        String variable3 = (String)job.getVariablesAsMap().get("variable2");
        System.out.println(variable3);
        sampleService.processService(job.getVariablesAsMap());
        client.newCompleteCommand(job.getKey())
                .send()
                .exceptionally( throwable -> { throw new RuntimeException("Could not complete job " + job, throwable); });

    }
}
