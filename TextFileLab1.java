
import java.util.ArrayList;

public class Product {

    static ArrayList<String> products = new ArrayList<>();

    public static void showMenu() {
        System.out.println("\n--- Product Management ---");
        System.out.println("1. Add Product");
        System.out.println("2. Show Products");
        System.out.print("Choose: ");

        int choice = Main.input.nextInt();

        if (choice == 1) {
            Main.input.nextLine();
            System.out.print("Enter Product Name: ");
            String name = Main.input.nextLine();

            products.add(name);
            System.out.println("Product added successfully!");

        } else if (choice == 2) {
            for (String p : products) {
                System.out.println("Product: " + p);
            }
        }
    }
}
