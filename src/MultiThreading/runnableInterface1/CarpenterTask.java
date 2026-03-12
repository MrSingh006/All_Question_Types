package MultiThreading.runnableInterface1;

public class CarpenterTask implements Runnable{

    String threadName;

    @Override
    public void run() {
        for(int i = 1;i<=5;i++)
        {
            threadName = Thread.currentThread().getName();
            System.out.println("Carpenter task : "+i+" :: name : "+threadName);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println("Carpenter Thread End");
    }
}
