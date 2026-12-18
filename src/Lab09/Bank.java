package Lab09;

public class Bank {
    public void transfer(Account from, Account to, int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сума переказу має бути додатною");
        }
        if (from == to) {
            return;
        }

        Account first = from;
        Account second = to;
        if (from.getId() > to.getId()) {
            first = to;
            second = from;
        }

        synchronized (first) {
            synchronized (second) {
                if (from.withdraw(amount)) {
                    to.deposit(amount);
                }
            }
        }
    }
}
