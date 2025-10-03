package com.example.demo.workers;

import com.example.demo.process.CustomerOnboardingGlueCode;
import com.example.demo.throughPut.JobCounter;
import io.camunda.zeebe.client.api.response.ActivatedJob;
import io.camunda.zeebe.client.api.worker.JobClient;
import io.camunda.zeebe.spring.client.annotation.JobWorker;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;

import javax.management.monitor.CounterMonitor;

@Component

public class RestWorker {

    private static Logger logger = LoggerFactory.getLogger(RestWorker.class);

    private String url = "http://localhost:9095";

    @Autowired
    private RestTemplate restTemplate;

//    @Autowired
//    private CounterMonitor counterMonitor;

    @Autowired
    private JobCounter jobCounter;

   // @JobWorker(type = "rest")//not using this as below we have used completecommand,autoComplete = true)
    public void getRestBlockingCall(final JobClient jobClient, final ActivatedJob activatedJob){
        jobCounter.init();

        logger.info("Invoke Rest Call ...");
        restTemplate.getForObject(url, String.class);
        logger.info("Finished Call ...");
        jobClient.newCompleteCommand(activatedJob.getKey())
                .send().join();

        jobCounter.inc();
    }

    @JobWorker(type = "rest")
    public void getRestNonBlockingCall(final JobClient jobClient, final ActivatedJob activatedJob){
        jobCounter.init();

        logger.info("Invoke Rest Call ...");
       Flux<String> response = WebClient.create()
                        .get().uri(url)
                        .retrieve().bodyToFlux(String.class);

       response.subscribe(
               subsriberResponse -> {
                   logger.info("Finished Call ...");
                   jobClient.newCompleteCommand(activatedJob.getKey())
                           .send()
                           .thenApply(jobResponse  -> {
                               jobCounter.inc();
                               return jobResponse;})
                           .exceptionally(t -> {throw new RuntimeException("Could not complete the job"+t.getMessage(),t); });
               },
               exception -> {
                   logger.error("Rest Invocation Problem ..."+exception.getMessage());
                   jobClient.newFailCommand(activatedJob.getKey())
                           .retries(2)
                           .errorMessage("Could not invoke REST API" + exception.getMessage()).send()
                           .exceptionally(t -> {throw new RuntimeException("Could not complete the job Exceptipn"+t.getMessage(),t); });
               });

    }
}
