package org.example.training1;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class LongTaskService {

    @Async
    public void doSmthLong(UUID id){
        System.out.println("Start " + id);

        try{
            Thread.sleep(10000);
        }catch (InterruptedException e){}

        System.out.println("End " + id);

    }
}
