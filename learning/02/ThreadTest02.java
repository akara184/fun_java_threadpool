class ThreadExampleRunnable2 implements Runnable {

    private String c;
    
    public ThreadExampleRunnable2(String c) {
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
                Thread.sleep(200);
            } catch (InterruptedException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
         
            
        }
        
    }

    
    
}
                                 

public class ThreadTest02 {
    public static void main(String[] args) throws InterruptedException {

        Thread t1 = new Thread(new ThreadExampleRunnable2("KA"));
        Thread t2 = new Thread(new ThreadExampleRunnable2("ME"));
        t1.setPriority(Thread.MAX_PRIORITY);
        t1.start();
        t1.join();
        t2.start();
        
        
    }

}
 
  


// === YIELD ===
// yield() - Cede o processador voluntariamente
// Permite que outra thread execute
// Não sai da fila, volta ao final dela
// É uma sugestão, não uma garantia

// === JOIN ===
// join() - Aguarda a conclusão de uma thread
// Bloqueia a thread atual até a outra terminar
// Usado para sincronizar execução entre threads
// Lança InterruptedException
