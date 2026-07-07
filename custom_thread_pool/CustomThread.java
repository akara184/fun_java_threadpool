import java.util.concurrent.Executor;

public class CustomThread {
    public static void main(String[] args) {

        
    }
	
}


class ExecutorImp implements Executor {

    @Override
    public void execute(Runnable command) {
        new Thread(command).start();
        
    }


    
    
}
