public class ThreadAccountTeste01 implements Runnable {
    private Account account = new Account();
        
    public static void main(String[] args) {
        ThreadAccountTeste01 threadAccountTeste01 = new ThreadAccountTeste01();
        Thread t1 = new Thread(threadAccountTeste01, "Hestia");
        Thread t2 = new Thread(threadAccountTeste01, "Bell Ring");
        t1.start();
        t2.start();
    }
    
    @Override
    public void run() {
        for (int i = 0; i < 5 ; i++) {
            withdrawl(10);
        }
        if (account.getBalance() < 0) {
            System.out.println("NÃO TEM COMO");
        }
    }


    private synchronized void withdrawl(int amount) {
        synchronized (account) {
            if (account.getBalance() >= amount) {
                System.out.println(getThreadName() + " Está indo sacar  ");
                account.withdrawal(amount);

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }

                System.out.println(getThreadName() + " completou o saque, valor atual da conta "
                        + account.getBalance());

            } else {
                System.out.println("Sem dinheiro para " + getThreadName() + " Efetuar o saque "
                        + account.getBalance());
            }
        }
    }

    private String getThreadName() {
        return Thread.currentThread().getName();
            
    }
}
