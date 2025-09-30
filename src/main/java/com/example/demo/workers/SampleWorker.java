package com.example.demo.workers;

import io.camunda.zeebe.client.api.response.ActivatedJob;
import io.camunda.zeebe.client.api.worker.JobClient;
import io.camunda.zeebe.spring.client.annotation.JobWorker;
import io.camunda.zeebe.spring.client.annotation.Variable;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@Component
public class SampleWorker {

    //these methods extracts variables from Zeebee

    @JobWorker(type="hello", autoComplete = true)
    public void sendNotifictions(final ActivatedJob activatedJob){
       System.out.println("started");
    }

    @JobWorker(type="printOut", autoComplete = true)
    public void sendNotifiction(final ActivatedJob activatedJob){
        System.out.println("rest out finished");
        Map<String,Object> variable = activatedJob.getVariablesAsMap();
        System.out.println("variable printed "+ variable.toString());

    }


    @JobWorker(type = "user")
    public Map<String, Object> handleJobFoo(final JobClient client, final ActivatedJob job, @Variable String user1) {
        System.out.println("*** Service Task Execution 1 ***");
        System.out.println(user1);
        Map<String, Object> variable = new HashMap<String, Object>();
        variable.put("user1","100");
        System.out.println("User task logic executed for: " + job.getProcessInstanceKey());

        // Complete the job
        client.newCompleteCommand(job.getKey())
                .send()
                .join();

        System.out.println("User task completed: " + job.getElementId());
        return variable;

    }

    @JobWorker(type = "order")
    public void sendOrder(final ActivatedJob job, @Variable String orderInfo2){
        System.out.println("*** Service Task Execution 2 ***");
        System.out.println(orderInfo2);
        int variable3 = (Integer) job.getVariablesAsMap().get("orderInfo2");
        System.out.println(variable3);
        if(variable3>99)
             System.out.println("Value Greater received");
    }
}
