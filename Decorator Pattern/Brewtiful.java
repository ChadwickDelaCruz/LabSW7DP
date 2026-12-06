public class Brewtiful {
    private static final String SHOP_NAME = "Brewtiful";

    public static void main(String[] args) {
        System.out.println("=== Welcome to " + SHOP_NAME + " ===");
        System.out.println();

        Coffee order1 = new BlackCoffee();
        print(1, order1);

        Coffee order2 = new Milk(new BlackCoffee());
        print(2, order2);

        Coffee order3 = new CaramelSyrup(new Milk(new BlackCoffee()));
        print(3, order3);

        Coffee order4 = new Milk(new Milk(new CaramelSyrup(new BlackCoffee())));
        print(4, order4);

        System.out.println();
        System.out.println("Thank you for visiting " + SHOP_NAME + "!");
    }

    private static void print(int orderNo, Coffee coffee) {
        System.out.println("Order #" + orderNo + ": " + coffee.getDescription()
                + " = \u20B1" + String.format("%.2f", coffee.getCost()));
    }
}
