package org.example.training4;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

@Service
public class TaskQueueService {

    private final BlockingQueue<Runnable> blockingQueue = new LinkedBlockingQueue<>();
    private final int NUM_OF_WORKERS = 3;

    @PostConstruct
    public void init() {
        for (int i = 0; i < NUM_OF_WORKERS; i++) {
            Thread worker = new Thread(new Worker(blockingQueue), "worker " + i);
            worker.start();
        }
    }

    public void addTask(Runnable task){
        try{
            blockingQueue.put(task);
        }catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }
    }
}
