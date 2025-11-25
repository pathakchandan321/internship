package Level3.Task2;

import java.util.concurrent.locks.ReentrantLock;

class BankAccount {
    private int balance = 1000;
    private final ReentrantLock lock = new ReentrantLock();

    public synchronized void deposit(int amount) {
        System.out.println(Thread.currentThread().getName()
                + " depositing: " + amount);

        balance += amount;

        System.out.println("Balance after deposit: " + balance);
    }

    public void withdraw(int amount) {
        lock.lock();
        try {
            System.out.println(Thread.currentThread().getName()
                    + " withdrawing: " + amount);

            if (balance >= amount) {
                balance -= amount;
                System.out.println("Balance after withdrawal: " + balance);
            } else {
                System.out.println("Not enough balance!");
            }

        } finally {
            lock.unlock();
        }
    }

    public int getBalance() {
        return balance;
    }
}

class DepositTask implements Runnable {
    private BankAccount account;
    public DepositTask(BankAccount account) {
        this.account = account;
    }

    public void run() {
        for (int i = 0; i < 3; i++) {
            account.deposit(200);
            try { Thread.sleep(100); } catch (Exception ignored) {}
        }
    }
}

class WithdrawTask implements Runnable {
    private BankAccount account;
    public WithdrawTask(BankAccount account) {
        this.account = account;
    }

    public void run() {
        for (int i = 0; i < 3; i++) {
            account.withdraw(150);
            try { Thread.sleep(100); } catch (Exception ignored) {}
        }
    }
}

public class BankBalance {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();

        Thread t1 = new Thread(new DepositTask(account), "Depositor-1");
        Thread t2 = new Thread(new WithdrawTask(account), "Withdrawer-1");

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (Exception ignored) {}

        System.out.println("\nFinal Balance: " + account.getBalance());
    }
}