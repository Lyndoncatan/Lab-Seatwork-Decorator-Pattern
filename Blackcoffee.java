// 2. Concrete Component: Black Coffee
class BlackCoffee implements Coffee {
    @Override
    public String getDescription() {
        return "Black Coffee";
    }

    @Override
    public double getCost() {
        return 100.00;
    }
}

// Concrete Component: Espresso (new base type)
class Espresso implements Coffee {
    @Override
    public String getDescription() {
        return "Espresso";
    }

    @Override
    public double getCost() {
        return 120.00; // Base cost for Espresso
    }
}