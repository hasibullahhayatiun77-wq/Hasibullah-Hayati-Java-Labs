
public class Inventory {

    static int stock = 0;

    public static void showMenu() {
        System.out.println("\n--- Inventory Management ---");
        System.out.println("1. Add Stock");
        System.out.println("2. Show Stock");
        System.out.print("Choose: ");

        int choice = Main.input.nextInt();

        if (choice == 1) {
            System.out.print("Enter quantity: ");
            int quantity = Main.input.nextInt();

            if (quantity > 0) {
                stock += quantity;
                System.out.println("Stock updated successfully!");
            } else {
                System.out.println("Invalid quantity!");
            }

        } else if (choice == 2) {
            System.out.println("Available Stock: " + stock);
        }
    }
}
