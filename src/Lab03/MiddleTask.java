package Lab03;

import java.time.LocalDate;

public class MiddleTask {
    public static void main(String[] args) {
        CardRegistry registry = new CardRegistry();
        Turnstile turnstile = new Turnstile(registry, 10);
        LocalDate today = LocalDate.now();

        TravelCard pupil = registry.issue(CardType.PUPIL, Plan.TEN_DAYS, today);
        TravelCard student = registry.issue(CardType.STUDENT, Plan.MONTH, today);
        TravelCard regular = registry.issue(CardType.REGULAR, Plan.FIVE_RIDES, today);
        TravelCard wallet = registry.issue(CardType.REGULAR, Plan.BALANCE, today);

        check(turnstile, pupil, today.plusDays(9));
        check(turnstile, pupil, today.plusDays(10));
        check(turnstile, student, today);
        check(turnstile, student, today.plusMonths(1));

        for (int i = 0; i < 6; i++) {
            check(turnstile, regular, today);
        }
        System.out.println("Залишок поїздок: " + regular.getRides());

        wallet.topUp(15);
        check(turnstile, wallet, today);
        check(turnstile, wallet, today);
        System.out.println("Баланс: " + wallet.getBalance() + " грн");
        check(turnstile, null, today);

        System.out.println();
        turnstile.printTotal();
        turnstile.printByType();
    }

    private static void check(Turnstile turnstile, TravelCard card, LocalDate date) {
        String name = "Картку не зчитано";
        if (card != null) {
            name = "№" + card.getId() + " " + card.getTicketType();
        }
        boolean passed = turnstile.check(card, date);
        String result = passed ? "прохід дозволено" : "відмовлено";
        System.out.println(date + " " + name + " — " + result);
    }
}
