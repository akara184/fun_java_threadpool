import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class CustomThread {
    public static void main(String[] args) {
        ThreadPoolExecutor executor = new ThreadPoolExecutor(
                                                             2, // core pool size 
                                                             4, // maximum pool-size
                                                             10,// keep-alive time
                                                             TimeUnit.SECONDS,  // time unit for the keep-alive time (10 seconds)
                                                             new ArrayBlockingQueue<>(8), //work queue size
                                                             new CustomThreadFactory(), // custom thread factory for creating new threads
                                                             new CustomRejectedExecutionHandler() // custom handler for rejected                                                                      
        );

        for (int i = 1; i <= 10; i++) {
            int taskId = i;
            executor.submit(() -> {
                System.out.println("Executing Task: " + taskId + " by " + Thread.currentThread().getName());
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

            });
        }

        System.out.println("Active Threads: " + executor.getActiveCount());
        System.out.println("Task Count: " + executor.getTaskCount());
        System.out.println("Pool Size: " + executor.getPoolSize());

        executor.shutdown();

    }

}

class CustomThreadFactory implements ThreadFactory {
    private AtomicInteger counter = new AtomicInteger(0);

    @Override
    public Thread newThread(Runnable r) {
        return new Thread(r, "CustomThread- " + counter.getAndIncrement());
    }

}

class CustomRejectedExecutionHandler implements RejectedExecutionHandler{

    @Override
    public void rejectedExecution(Runnable r, ThreadPoolExecutor executor) {
        System.out.println("Task rejected: " + r.toString());
        
    }
    
    
}
