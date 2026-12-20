
import java.util.ArrayList;
import java.util.Scanner;

public class Employee {

    static ArrayList<String> names = new ArrayList<>();
    static ArrayList<Integer> ids = new ArrayList<>();

    public static void showMenu() {
        Scanner sc = new Scanner(System.in);

        System.out.println("\n--- Employee Management ---");
        System.out.println("1. Add Employee");
        System.out.println("2. Show Employees");
        System.out.print("Choose: ");

        int choice = sc.nextInt();

        if (choice == 1) {
            System.out.print("Enter ID: ");
            int id = sc.nextInt();

            sc.nextLine();
            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            ids.add(id);
            names.add(name);

            System.out.println("Employee added successfully!");

        } else if (choice == 2) {
            for (int i = 0; i < names.size(); i++) {
                System.out.println(
                    "ID: " + ids.get(i) +
                    " | Name: " + names.get(i)
                );
            }
        }
    }
}
