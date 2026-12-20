
public class Salary {

    public static void showMenu() {
        System.out.println("\n--- Salary Management ---");

        System.out.print("Enter employee name: ");
        Main.input.nextLine();
        String name = Main.input.nextLine();

        System.out.print("Enter monthly salary: ");
        double salary = Main.input.nextDouble();

        if (salary > 0) {
            System.out.println("Employee: " + name);
            System.out.println("Monthly Salary: " + salary);
            System.out.println("Yearly Salary: " + (salary * 12));
        } else {
            System.out.println("Invalid salary!");
        }
    }
}
