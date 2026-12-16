package MultiThreading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Thread3 {
    public static void main(String[] args) throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(5);

        for(int i = 0 ; i < 8 ; i++){
            int taskId = i;
            executor.submit(()->{
                System.out.println("Task :" + taskId + " " + Thread.currentThread().getName());
            });
        }

        executor.shutdown();

        if (executor.awaitTermination(10, TimeUnit.SECONDS)) {
            System.out.println("All tasks completed.");
        } else {
            executor.shutdownNow();
        }
    }
}
