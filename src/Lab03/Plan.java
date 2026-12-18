package Lab03;

public enum Plan {
    MONTH("місяць"),
    TEN_DAYS("10 днів"),
    FIVE_RIDES("5 поїздок"),
    TEN_RIDES("10 поїздок"),
    BALANCE("накопичувальна");

    private final String name;

    Plan(String name) {
        this.name = name;
    }

    public String toString() {
        return name;
    }
}
