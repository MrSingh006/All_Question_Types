package MultiThreading.runnableInterface1;

public class PainterTask implements Runnable{

    String threadName;

    @Override
    public void run() {
        for(int i = 1;i<=5;i++)
        {
            threadName = Thread.currentThread().getName();
            System.out.println("Painter task : "+i+" :: name : "+threadName);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println("Painter Thread End");
    }
}
