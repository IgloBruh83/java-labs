package Lab07.task_2_2;

/**
 * Created by olenasyrota on 6/28/16.
 */
public class LineItem {

    private String name;
    private final double value;
    private final int quantity;

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getValue() {
        return this.value;
    }

    public LineItem(String name, double value) {
        this(name, value, 1);
    }

    public LineItem(String name, double value, int quantity) {
        if (quantity < 1) {
            throw new IllegalArgumentException("Кількість має бути додатною");
        }
        this.quantity = quantity;
        this.name = name;
        this.value = value;
    }

    public double getTotalValue() {
        return value * quantity;
    }

    @Override
    public String toString() {
        return this.name + " $ " + this.getValue() + " x " + quantity;
    }
}