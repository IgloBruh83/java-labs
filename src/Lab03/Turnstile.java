package Lab03;

import java.time.LocalDate;
import java.util.LinkedHashMap;

public class Turnstile {
    private final CardRegistry registry;
    private final int fare;
    private final Statistics total = new Statistics();
    private final LinkedHashMap<String, Statistics> byType = new LinkedHashMap<>();

    public Turnstile(CardRegistry registry, int fare) {
        this.registry = registry;
        this.fare = fare;
    }

    public boolean check(TravelCard card, LocalDate date) {
        String type = "Невідома картка";
        boolean passed = false;

        if (registry.isRegistered(card)) {
            type = card.getTicketType();
            passed = card.use(date, fare);
        }

        total.record(passed);
        if (!byType.containsKey(type)) {
            byType.put(type, new Statistics());
        }
        byType.get(type).record(passed);
        return passed;
    }

    public void printTotal() {
        System.out.println("Усього: " + total);
    }

    public void printByType() {
        for (String type : byType.keySet()) {
            System.out.println(type + ": " + byType.get(type));
        }
    }
}
