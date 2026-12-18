package Lab09;

import java.util.concurrent.atomic.AtomicLong;

public class Account {
    private static final AtomicLong nextId = new AtomicLong();

    private final long id = nextId.incrementAndGet();
    private long balance;

    public Account(int initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Початковий баланс не може бути від'ємним");
        }
        balance = initialBalance;
    }

    public long getId() {
        return id;
    }

    public synchronized long getBalance() {
        return balance;
    }

    synchronized boolean withdraw(int amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    synchronized void deposit(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сума поповнення має бути додатною");
        }
        balance += amount;
    }
}
