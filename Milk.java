/**
 * Concrete decorator that adds Milk to a {@link Coffee} order.
 */
public class Milk extends CoffeeDecorator {
    private static final double MILK_COST = 25.00;

    /**
     * Wraps a coffee order with Milk.
     *
     * @param wrappedCoffee the coffee component to decorate
     */
    public Milk(Coffee wrappedCoffee) {
        super(wrappedCoffee);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", Milk";
    }

    @Override
    public double getCost() {
        return super.getCost() + MILK_COST;
    }
}
