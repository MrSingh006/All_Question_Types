package MultiThreading.runnableInterface1;

public class AssignTask {
    public static void main(String[] args) throws InterruptedException {
        CarpenterTask carpenter = new CarpenterTask();
        PainterTask painter = new PainterTask();

        Thread carpenterThread = new Thread(carpenter,"carpenterThread");
        Thread painterThread = new Thread(painter);

        carpenterThread.start();
        painterThread.start();

        for(int i = 1;i<=5;i++)
        {
            System.out.println("Main task : "+i+" :: name : "+Thread.currentThread().getName());
            Thread.sleep(1000);
        }

        System.out.println("Main Thread End");
    }
}
