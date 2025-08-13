package org.example.training3;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskQueueService taskQueueService;

    @PostMapping("/add")
    public String addTask(){
        Task task = new Task();
        taskQueueService.addTask(task);
        return "Task " + task.getId() + " added";
    }

}
