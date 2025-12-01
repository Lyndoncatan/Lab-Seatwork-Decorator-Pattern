// 4. Concrete Decorator: Milk
class Milk extends CoffeeDecorator {
    public Milk(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        // Appends its description to the wrapped object's description
        return super.getDescription() + ", Milk";
    }

    @Override
    public double getCost() {
        // Adds its cost to the wrapped object's cost
        return super.getCost() + 25.00;
    }
}

// Concrete Decorator: CaramelSyrup
class CaramelSyrup extends CoffeeDecorator {
    public CaramelSyrup(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", Caramel Syrup";
    }

    @Override
    public double getCost() {
        return super.getCost() + 40.00;
    }
}

// Example of another Concrete Decorator: Whipped Cream
class WhippedCream extends CoffeeDecorator {
    public WhippedCream(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", Whipped Cream";
    }

    @Override
    public double getCost() {
        return super.getCost() + 30.00;
    }
}