import java.util.*;

public class RestaurantDemo {
    public static void main(String[] args) {
        List<MenuItem> menu = new ArrayList<>();
        menu.add(new FoodItem("Pasta", 250, 600));
        menu.add(new BeverageItem("Coke", 100, false));
        menu.add(new BeverageItem("Beer", 200, true));
        menu.add(new DessertItem("Chocolate Cake", 150, 40));

        Scanner sc = new Scanner(System.in);
        String choice = "";

        do {
            System.out.println("\nRestaurant Management Menu:");
            System.out.println("1. Show Nutrition Info");
            System.out.println("2. Show Discounted Prices");
            System.out.println("X. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextLine().trim();

            MenuVisitor visitor = null;

            switch (choice) {
                case "1":
                    visitor = new NutritionCalculationVisitor();
                    break;
                case "2":
                    visitor = new DiscountOfferVisitor();
                    break;
                case "X":
                case "x":
                    System.out.println("Exiting.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }

            if (visitor != null) {
                System.out.println("\nApplying Visitor:");
                for (MenuItem item : menu) {
                    item.accept(visitor);
                }
            }

        } while (!choice.equalsIgnoreCase("X"));

        sc.close();
    }
}
