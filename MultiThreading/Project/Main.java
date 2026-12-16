package MultiThreading.Project;

import java.math.BigDecimal;
import java.util.concurrent.Executors;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        BankAccount bankAccount = new BankAccount("Gopal",new BigDecimal(0));

        ExecutorService executor = Executors.newFixedThreadPool(3);

        executor.submit(()->{bankAccount.deposit(new BigDecimal(5000));});
        executor.submit(()->{bankAccount.withdraw(new BigDecimal(500));});
        executor.submit(()->{bankAccount.deposit(new BigDecimal(5000));});
        executor.submit(()->{bankAccount.withdraw(new BigDecimal(20000));});

        executor.shutdown();

        if(executor.awaitTermination(10, TimeUnit.SECONDS))
        {
            System.out.println("All tasks finished successfully" + bankAccount.getBalance());
        }

    }
}
