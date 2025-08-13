package org.example.training2;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.*;

public class ExecutorExample{

    public static void main(String[] args) throws InterruptedException, ExecutionException {

        ExecutorService executor = Executors.newFixedThreadPool(3);
        List<Callable<String>> tasks = new ArrayList<>();

        for (int i = 0; i < 5; i++) {
            final int taskId = i;
            tasks.add(() -> {
                String uuid = UUID.randomUUID().toString();
                System.out.println("Start task " + taskId + " [" + uuid + "]");
                Thread.sleep(5000);
                System.out.println("End task " + taskId + " [" + uuid + "]");
                return "Result from task " + taskId;
            });
        }

        List<Future<String>> results = executor.invokeAll(tasks);

        for (Future<String> result : results) {
            System.out.println("Result from task " + result.get());
        }

        executor.shutdown();
    }
}
