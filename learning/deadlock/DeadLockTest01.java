public class DeadLockTest01 {
    public static void main(String[] args) {
        Object lock1 = new Object();
        Object lock2 = new Object();
        Runnable r1 = () -> {
            synchronized (lock1) {
                System.out.println("Thread 1: Segurando lock 1 ");
                System.out.println("Thread 1: Esperando lock 2");
                synchronized (lock2) {
                    System.out.println("Thread 1: Segurando lock 2 ");
                }
            }
            
        };
        Runnable r2 = () -> {
            synchronized (lock2) {
                System.out.println("Thread 2: Segurando lock 2 ");
                System.out.println("Thread 2: Esperando lock 1 ");
                synchronized (lock1) {
                    System.out.println("Thread 2: Segurando lock 1 ");
                }
            }

        };
        new Thread(r1).start();
        new Thread(r2).start();
       
    }
	
}


// In concurrent computing, deadlock is any situation in which no member of some group of entities can proceed
//because each waits for another member, including itself, to take action, such as
//sending a message or, more commonly, releasing a lock

// Deadlock ocorre em um sistema de computador quando dois ou mais processos se encontram em um estado de espera permanente porque cad// a processo está esperando por um recurso que está sendo ocupado por outro processo.
// Em outras palavras, cada processo na situação de deadlock está esperando por um evento que só pode ser causado por outro processo
// na mesma situação. Isso resulta em um impasse, onde nenhum dos processos pode avançar.
