# decoratorPatternSeatwork

## Assignment Instructions: Customizing Coffee Orders

A popular coffee shop, **"Brewtiful,"** wants a flexible way to calculate the cost and list the ingredients of customized coffee orders. Customers can choose a basic coffee type, and then add various toppings or flavor shots. The system must allow for any combination of additions.

### Key Requirements

- **Core Component**: A basic coffee (e.g., Espresso, Black Coffee) with a base cost.
- **Dynamic Enhancements**: Additions like Milk, Sugar, Caramel Syrup, or Whipped Cream must be applied on top of the basic coffee.
- **Combinability**: Customers should be able to combine multiple additions (e.g., an Espresso with Milk and Caramel).
- **Interface Consistency**: All components (basic coffee and additions) should share a common interface so that additions can wrap other additions or the base coffee.

### Implementation Structure (Coffee Shop)

1. **The Component Interface**
   Defines the common operations for both the basic item and the decorators.
   - **Interface**: `Coffee`
   - **Operations**: `getDescription()` (returns the ingredients) and `getCost()` (returns the price).

2. **The Concrete Component**
   The original, basic object that will be decorated.
   - **Class**: `BlackCoffee`
   - **Implementation**:
     - `getDescription()`: returns `"Black Coffee"`
     - `getCost()`: returns `₱ 100.00`

3. **The Decorator Abstraction**
   Ensures the decorator classes implement the `Coffee` interface and hold a reference to the `Coffee` object they are wrapping.
   - **Abstract Class**: `CoffeeDecorator` (implements `Coffee`)
   - **Implementation**: Holds a private `Coffee` object (`wrappedCoffee`) and has a constructor/setter to wrap it. Its methods delegate to the wrapped object's method before subclasses add their own enhancement.

4. **The Concrete Decorators**
   Add specific features (cost and description) to the wrapped `Coffee` object.
   - **Class**: `Milk` (extends `CoffeeDecorator`)
     - `getDescription()`: returns `wrappedCoffee.getDescription() + ", Milk"`
     - `getCost()`: returns `wrappedCoffee.getCost() + ₱ 25.00`
   - **Class**: `CaramelSyrup` (extends `CoffeeDecorator`)
     - `getDescription()`: returns `wrappedCoffee.getDescription() + ", Caramel Syrup"`
     - `getCost()`: returns `wrappedCoffee.getCost() + ₱ 40.00`

## UML Class Diagram

```mermaid
classDiagram
    class Coffee {
        <<interface>>
        +getDescription() String
        +getCost() double
    }

    class BlackCoffee {
        +getDescription() String
        +getCost() double
    }

    class CoffeeDecorator {
        <<abstract>>
        -wrappedCoffee: Coffee
        +CoffeeDecorator(wrappedCoffee: Coffee)
        +setWrappedCoffee(wrappedCoffee: Coffee) void
        +getDescription() String
        +getCost() double
    }

    class Milk {
        -MILK_COST: double$
        +Milk(wrappedCoffee: Coffee)
        +getDescription() String
        +getCost() double
    }

    class CaramelSyrup {
        -CARAMEL_SYRUP_COST: double$
        +CaramelSyrup(wrappedCoffee: Coffee)
        +getDescription() String
        +getCost() double
    }

    class Main {
        -printOrder(coffee: Coffee)$ void
        +main(args: String[])$ void
    }

    Coffee <|.. BlackCoffee : implements
    Coffee <|.. CoffeeDecorator : implements
    CoffeeDecorator o--> Coffee : wraps
    CoffeeDecorator <|-- Milk : extends
    CoffeeDecorator <|-- CaramelSyrup : extends
    Main ..> Coffee : uses
```

## Project Files

- `Coffee.java` — Component interface
- `BlackCoffee.java` — Concrete component (`Black Coffee`, `₱ 100.00`)
- `CoffeeDecorator.java` — Abstract decorator wrapping a `Coffee` instance
- `Milk.java` — Concrete decorator adding Milk (`+ ₱ 25.00`)
- `CaramelSyrup.java` — Concrete decorator adding Caramel Syrup (`+ ₱ 40.00`)
- `Main.java` — Driver program demonstrating single and combined coffee orders

## How to Compile and Run

```bash
javac *.java
java Main
```
