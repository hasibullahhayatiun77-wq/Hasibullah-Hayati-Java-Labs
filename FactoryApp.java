
public class Production {

    static int totalProduction = 0;

    public static void showMenu() {
        System.out.println("\n--- Production Management ---");
        System.out.print("Enter produced quantity: ");

        int quantity = Main.input.nextInt();

        if (quantity > 0) {
            totalProduction += quantity;
            System.out.println("Production recorded successfully!");
        } else {
            System.out.println("Invalid quantity!");
        }
    }
}
