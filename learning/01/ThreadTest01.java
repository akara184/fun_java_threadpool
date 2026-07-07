class ThreadExample extends Thread {
    private char c;

    public ThreadExample(char c) {
        this.c = c;
    }

    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName());
        for (int i = 0; i < 500; i++) {
            System.out.print(c);

            if (i % 100 == 0) {
                System.out.println();
            }

        }

    }
}



class ThreadExampleRunnable implements Runnable {

    private char c;
    
    public ThreadExampleRunnable(char c) {
        this.c = c;
    }

    @Override
    public void run(){

        System.out.println(Thread.currentThread().getName());
        for (int i = 0; i < 500; i++) {
            System.out.print(c);
            if (i % 100 == 0) {
                System.out.println();
            }
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            
        }
        
    }

    
    
}
                                 

public class ThreadTest01 {
    public static void main(String[] args) {

        // ThreadExample t1 = new ThreadExample('A');
        // ThreadExample t2 = new ThreadExampleunnable('B');
        // ThreadExample t3 = new ThreadExampleunnable('C');
        // ThreadExample t4 = new ThreadExampleunnable('D');

        Thread t1 = new Thread(new ThreadExampleRunnable('A'), "T1-A");
        Thread t2 = new Thread(new ThreadExampleRunnable('B'), "T2-B");
        Thread t3 = new Thread(new ThreadExampleRunnable('C'), "T3-C");
        Thread t4 = new Thread(new ThreadExampleRunnable('D'), "T4-D");

        t4.setPriority(Thread.MAX_PRIORITY);

        t1.start();
        t2.start();
        t3.start();
        t4.start();

    }

}



// Thread t1 = new Thread(() -> {

// O Motivo que dar para escrever assim é por que o Thread
// implementa a interface Runnable, e as mesma possui:
// @FunctionalInterface
  
// public Thread(Runnable task) {
//       this((ThreadGroup)null, (String)null, 0, task, 0L, (AccessControlContext)null);
// }                
// });

