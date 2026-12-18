package Lab03;

import java.time.LocalDate;
import java.util.HashMap;

public class CardRegistry {
    private final HashMap<Integer, TravelCard> cards = new HashMap<>();
    private int nextId = 1;

    public TravelCard issue(CardType type, Plan plan, LocalDate date) {
        TravelCard card = new TravelCard(nextId, type, plan, date);
        cards.put(nextId, card);
        nextId++;
        return card;
    }

    public boolean isRegistered(TravelCard card) {
        return card != null && cards.get(card.getId()) == card;
    }
}
