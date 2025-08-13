package org.example.training3;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

@Service

public class TaskQueueService {
    private final BlockingQueue<Task> taskQueue = new LinkedBlockingQueue<>();

    @PostConstruct
    public void startConsumer(){
        Thread concumerThread = new Thread(() -> {
            while(true){
                try{
                    Task task = taskQueue.take();
                    System.out.println("Start processing task " + task.getId());
                    Thread.sleep(3000);
                    System.out.println("Finished processing task " + task.getId());
                }catch (InterruptedException e){
                    Thread.currentThread().interrupt();
                    break;
                }

            }
        });

        concumerThread.setDaemon(true);
        concumerThread.start();
    }

    public void addTask(Task task){
        taskQueue.offer(task);
        System.out.println("Task " + task.getId() + " added to queue");
    }

}
