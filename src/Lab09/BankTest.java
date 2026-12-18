package Lab09;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadLocalRandom;

public class BankTest {
    public static void main(String[] args) throws InterruptedException {
        Bank bank = new Bank();
        Account[] accounts = new Account[100];
        for (int i = 0; i < accounts.length; i++) {
            accounts[i] = new Account(ThreadLocalRandom.current().nextInt(1, 10001));
        }

        long before = totalBalance(accounts);
        System.out.println("Загальна сума до переказів: " + before);

        // Усі потоки отримують спільний сигнал старту після створення останнього.
        CountDownLatch start = new CountDownLatch(1);
        Thread[] threads = new Thread[5000];
        for (int i = 0; i < threads.length; i++) {
            threads[i] = Thread.startVirtualThread(() -> {
                try {
                    start.await();
                    randomTransfer(bank, accounts);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }

        start.countDown();
        for (Thread thread : threads) {
            thread.join();
        }

        long after = totalBalance(accounts);
        System.out.println("Загальна сума після переказів: " + after);
        if (before != after) {
            throw new IllegalStateException("Загальна сума змінилася");
        }
        System.out.println("Суми збігаються, від'ємних балансів немає.");
    }

    private static void randomTransfer(Bank bank, Account[] accounts) {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        Account from = accounts[random.nextInt(accounts.length)];
        Account to;
        do {
            to = accounts[random.nextInt(accounts.length)];
        } while (from == to);

        int amount = random.nextInt(1, 1001);
        bank.transfer(from, to, amount);
    }

    private static long totalBalance(Account[] accounts) {
        long total = 0;
        for (Account account : accounts) {
            long balance = account.getBalance();
            if (balance < 0) {
                throw new IllegalStateException("Від'ємний баланс рахунку " + account.getId());
            }
            total += balance;
        }
        return total;
    }
}
