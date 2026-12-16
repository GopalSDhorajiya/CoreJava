package MultiThreading;

class CookingWork extends Thread
{
    public  void run()
    {
        System.out.println("Cooking Work starting");
        System.out.println(Thread.currentThread().getName());
    }
}
class CleaningWork implements Runnable
{
    public  void run()
    {
        System.out.println("Cleaning work starting");
        System.out.println(Thread.currentThread().getName());
    }
}
public class Thread1 {
    public static  void main(String[] args) {
        Thread t1 = new CookingWork();
        Thread t2 = new Thread(new CleaningWork());
        t1.start();
        t2.start();
        System.out.println("Main Thread");
        System.out.println(Thread.currentThread().getName());
    }
}
