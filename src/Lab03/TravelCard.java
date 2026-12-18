package Lab03;

import java.time.LocalDate;

public class TravelCard {
    private final int id;
    private final CardType type;
    private final Plan plan;
    private final LocalDate start;
    private LocalDate end;
    private int rides;
    private int balance;

    TravelCard(int id, CardType type, Plan plan, LocalDate start) {
        if (plan == Plan.BALANCE && type != CardType.REGULAR) {
            throw new IllegalArgumentException("Накопичувальна картка може бути лише звичайною");
        }

        this.id = id;
        this.type = type;
        this.plan = plan;
        this.start = start;

        switch (plan) {
            case MONTH:
                end = start.plusMonths(1);
                break;
            case TEN_DAYS:
                end = start.plusDays(10);
                break;
            case FIVE_RIDES:
                rides = 5;
                break;
            case TEN_RIDES:
                rides = 10;
                break;
            case BALANCE:
                balance = 0;
                break;
        }
    }

    public int getId() {
        return id;
    }

    public String getTicketType() {
        return type + " (" + plan + ")";
    }

    public void topUp(int amount) {
        if (plan == Plan.BALANCE && amount > 0) {
            balance += amount;
        }
    }

    public int getBalance() {
        return balance;
    }

    public int getRides() {
        return rides;
    }

    boolean use(LocalDate date, int fare) {
        if (date.isBefore(start)) {
            return false;
        }
        if (end != null) {
            return date.isBefore(end);
        }
        if (plan == Plan.BALANCE) {
            if (balance < fare) {
                return false;
            }
            balance -= fare;
            return true;
        }
        if (rides == 0) {
            return false;
        }
        rides--;
        return true;
    }
}
