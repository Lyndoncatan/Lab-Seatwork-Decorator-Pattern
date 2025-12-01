// 5. Client Code (Order Simulation)
public class CoffeeShopSimulator {
    public static void main(String[] args) {
        System.out.println("--- Brewtiful Coffee Order System ---");

        // Order 1: Black Coffee with Milk and Whipped Cream
        Coffee order1 = new BlackCoffee();
        order1 = new Milk(order1);          // Wrap Black Coffee with Milk
        order1 = new WhippedCream(order1);  // Wrap Milk with Whipped Cream

        System.out.println("\nOrder 1:");
        System.out.println("Ingredients: " + order1.getDescription());
        System.out.printf("Total Cost: ₱ %.2f%n", order1.getCost());
        // Expected: Black Coffee, Milk, Whipped Cream | ₱ 100.00 + ₱ 25.00 + ₱ 30.00 = ₱ 155.00

        // Order 2 (The specific requirement: Espresso with Milk and Caramel Syrup)
        Coffee order2 = new Espresso();
        order2 = new Milk(order2);           // Wrap Espresso with Milk
        order2 = new CaramelSyrup(order2);   // Wrap Milk with Caramel Syrup

        System.out.println("\nOrder 2:");
        System.out.println("Ingredients: " + order2.getDescription());
        System.out.printf("Total Cost: ₱ %.2f%n", order2.getCost());
        // Expected: Espresso, Milk, Caramel Syrup | ₱ 120.00 + ₱ 25.00 + ₱ 40.00 = ₱ 185.00
    }
}