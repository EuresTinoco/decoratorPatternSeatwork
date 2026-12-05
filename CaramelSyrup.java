/**
 * Concrete decorator that adds Caramel Syrup to a {@link Coffee} order.
 */
public class CaramelSyrup extends CoffeeDecorator {
    private static final double CARAMEL_SYRUP_COST = 40.00;

    /**
     * Wraps a coffee order with Caramel Syrup.
     *
     * @param wrappedCoffee the coffee component to decorate
     */
    public CaramelSyrup(Coffee wrappedCoffee) {
        super(wrappedCoffee);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", Caramel Syrup";
    }

    @Override
    public double getCost() {
        return super.getCost() + CARAMEL_SYRUP_COST;
    }
}
