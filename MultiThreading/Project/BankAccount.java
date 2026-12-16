package MultiThreading.Project;

import java.math.BigDecimal;

public class BankAccount {
    private String name;
    private BigDecimal balance;

    public BankAccount(String name, BigDecimal balance) {
        this.balance = balance;
        this.name = name;
    }

    public synchronized void deposit(BigDecimal amount) {
        System.out.println("Deposited " + amount);
        this.balance = this.balance.add(amount);

    }

    public synchronized void withdraw(BigDecimal amount) throws  InsuficientBalanceException {
        System.out.println("Withdrawing " + amount);
        if(0 > this.balance.compareTo(amount)) {
            System.out.println("inside exception");
            throw new InsuficientBalanceException("Insufe balance");
        }
        this.balance = this.balance.subtract(amount);
    }

    public BigDecimal getBalance() {
        return this.balance;
    }
}
