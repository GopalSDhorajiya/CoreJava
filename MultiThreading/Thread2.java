package MultiThreading;

import java.util.concurrent.atomic.AtomicInteger;

class Counter
{
//    private int c = 0;
//    public synchronized  void increment() // at a time only one thread can enter in this
//    {
//        c++;
////        synchronized (this) // this is sychronized block
////        {
////            c++;
////        }
//    }
    AtomicInteger c = new AtomicInteger(0);
    public void increment()
    {
        c.incrementAndGet();
    }


    public int getC() {
        return this.c.get();
    }
}
public class Thread2 {
    public static  void main(String[] args) {
        Counter counter = new Counter();

        Thread t1 = new Thread(()->{
            for(int i = 0 ; i < 100 ; i++)
            {
                counter.increment();
            }
        });

        Thread t2 = new Thread(()->{
            for (int i = 0 ; i < 100 ; i++){
                counter.increment();
            }
        });

        t1.start();
        t2.start();
        try {
            t1.join();
            t2.join();
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Counter :" + counter.getC());



    }


}
