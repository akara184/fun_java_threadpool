// Submitting tasksto ThreadPool

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;



public class ThreadPoolExample {
    public static void main(String[] args) {

        ExecutorService executor = Executors.newFixedThreadPool(2);

        for (int i = 1; i <= 5; i++) {
            Runnable worker = new WorkerThread(" " + i);
            executor.execute(worker);
        }
        executor.shutdown();

        while (!executor.isTerminated()) {

        }
        System.out.println("Finished all threads");

    }

}

class WorkerThread implements Runnable {
    private String command;


    public WorkerThread(String command) {
        this.command = command;
    }
    
    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName() + "start. Command = " + command);
        processCommand();
        System.out.println(Thread.currentThread().getName() + "End.");
    }

    private void processCommand() {
        try {
            Thread.sleep(5000);

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }


    @Override
    public String toString() {
        return this.command;
    }

}




















// newFixedThreadPool(int nThreads): Creates a thread pool with a fixed number of threads.

// newCachedThreadPool(): Creates a thread pool that creates new threads as needed but reuses previously constructed threads when they are available.

// newSingleThreadExecutor(): Creates a thread pool with a single worker thread.

// newScheduledThreadPool(int corePoolSize): Creates a thread pool that can schedule tasks to run after a delay or periodically.
