import java.util.Objects;

/**
 * Abstract decorator wrapping a {@link Coffee} instance to add enhancements dynamically.
 */
public abstract class CoffeeDecorator implements Coffee {
    private Coffee wrappedCoffee;

    /**
     * Creates a decorator wrapping the given coffee component.
     *
     * @param wrappedCoffee the coffee component to decorate
     */
    public CoffeeDecorator(Coffee wrappedCoffee) {
        this.wrappedCoffee = Objects.requireNonNull(wrappedCoffee, "Wrapped coffee cannot be null");
    }

    /**
     * Replaces the wrapped coffee component.
     *
     * @param wrappedCoffee the coffee component to decorate
     */
    public void setWrappedCoffee(Coffee wrappedCoffee) {
        this.wrappedCoffee = Objects.requireNonNull(wrappedCoffee, "Wrapped coffee cannot be null");
    }

    @Override
    public String getDescription() {
        return wrappedCoffee.getDescription();
    }

    @Override
    public double getCost() {
        return wrappedCoffee.getCost();
    }
}
