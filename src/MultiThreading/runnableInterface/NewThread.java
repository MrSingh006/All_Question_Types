package MultiThreading.runnableInterface;

public class NewThread implements Runnable{
    Thread t;

    NewThread()
    {
        t= new Thread(this,"Demo Thread");
        System.out.println("Child thread : "+t);
    }

    @Override
    public void run() {
        try
        {
            for (int i = 5; i > 0; i--)
            {
                System.out.println("Child thread : " + i);
                Thread.sleep(1000);
            }
        }
        catch (InterruptedException e)
        {
            System.out.println("Child interrupted.");
        }
        System.out.println("Exiting child thread.");
    }
}
