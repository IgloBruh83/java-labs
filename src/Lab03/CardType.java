package Lab03;

public enum CardType {
    PUPIL("Учнівська"),
    STUDENT("Студентська"),
    REGULAR("Звичайна");

    private final String name;

    CardType(String name) {
        this.name = name;
    }

    public String toString() {
        return name;
    }
}
