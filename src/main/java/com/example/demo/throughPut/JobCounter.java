package com.example.demo.throughPut;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.concurrent.atomic.AtomicInteger;

@Component
public class JobCounter {

    private static Logger logger = LoggerFactory.getLogger(JobCounter.class);
    private AtomicInteger count = new AtomicInteger();
    private long startUpTime = 0;
    private long endTime = 0;
    private long throughPutMax = 0;

    public void inc(){
        init();
        endTime = System.currentTimeMillis();
        int currentCount = count.addAndGet(1);

        logger.info("...compeleted (" + currentCount + "). "+ getThroughPutInfor(currentCount));
    }

    public void init() {
        if(startUpTime == 0)
            startUpTime = System.currentTimeMillis();
    }

    private String getThroughPutInfor(int currentCount) {

        long timeDiff = (endTime - startUpTime)/1000;

        if(timeDiff == 0)
            return "Current throughput Jobs "+currentCount;
        else {
            long throughPut = currentCount/timeDiff;
            if (throughPut>throughPutMax)
                throughPutMax=throughPut;
            return "Current throughput Jobs "+currentCount + " Max: "+throughPutMax;
        }
    }
}
