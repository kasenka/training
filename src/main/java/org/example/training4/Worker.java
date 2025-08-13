package org.example.training4;

import java.util.concurrent.BlockingQueue;

public class Worker implements Runnable{
    private final BlockingQueue<Runnable> blockingQueue;

    public Worker(BlockingQueue<Runnable> queue) {
        this.blockingQueue = queue;
    }

    @Override
    public void run() {
        while (true){
            try {
                Runnable task = blockingQueue.take();
                task.run();
            }catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
        }
    }
}
