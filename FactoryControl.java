
import java.util.Scanner;

public class Main {

    public static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== FACTORY MANAGEMENT SYSTEM =====");
            System.out.println("1. Employee Management");
            System.out.println("2. Product Management");
            System.out.println("3. Production Management");
            System.out.println("4. Inventory Management");
            System.out.println("5. Salary Management");
            System.out.println("6. Reports");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            choice = input.nextInt();

            switch (choice) {
                case 1: Employee.showMenu(); break;
                case 2: Product.showMenu(); break;
                case 3: Production.showMenu(); break;
                case 4: Inventory.showMenu(); break;
                case 5: Salary.showMenu(); break;
                case 6: Report.showReport(); break;
                case 0: System.out.println("Goodbye!"); break;
                default: System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }
}
