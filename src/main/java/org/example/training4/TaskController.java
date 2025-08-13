package org.example.training4;

import org.example.training4.TaskQueueService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.concurrent.BlockingQueue;

@Controller
@RequestMapping("/queue")
public class TaskController {

    private final TaskQueueService taskQueueService;

    public TaskController(TaskQueueService taskQueueService) {
        this.taskQueueService = taskQueueService;
    }

    @PostMapping("/submit")
    public String submit(@RequestParam(defaultValue = "default") String data){
        taskQueueService.addTask(() -> {
            String threadName = Thread.currentThread().getName();
            System.out.println("Processing task [" + data + "] in " + threadName);
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.println("Finished task [" + data + "] in " + threadName);
        });
        return "Task submitted";
    }

}
