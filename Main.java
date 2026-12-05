/**
 * Demonstrates customized coffee orders at Brewtiful using the Decorator Pattern.
 */
public class Main {
    private static void printOrder(Coffee coffee) {
        System.out.printf("Order: %s | Cost: PHP %.2f%n", coffee.getDescription(), coffee.getCost());
    }

    public static void main(String[] args) {
        Coffee plainBlack = new BlackCoffee();
        printOrder(plainBlack);

        Coffee blackWithMilk = new Milk(new BlackCoffee());
        printOrder(blackWithMilk);

        Coffee blackWithCaramel = new CaramelSyrup(new BlackCoffee());
        printOrder(blackWithCaramel);

        Coffee blackWithMilkAndCaramel = new CaramelSyrup(new Milk(new BlackCoffee()));
        printOrder(blackWithMilkAndCaramel);

        Coffee doubleCaramelMilkCoffee = new CaramelSyrup(new CaramelSyrup(new Milk(new BlackCoffee())));
        printOrder(doubleCaramelMilkCoffee);
    }
}
