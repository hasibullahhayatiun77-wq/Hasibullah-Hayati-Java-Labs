
public class Report {

    public static void showReport() {
        System.out.println("\n===== FACTORY REPORT =====");

        System.out.println(
            "Total Employees: " + Employee.names.size()
        );

        System.out.println(
            "Total Products: " + Product.products.size()
        );

        System.out.println(
            "Total Production: " + Production.totalProduction
        );

        System.out.println(
            "Available Stock: " + Inventory.stock
        );

        System.out.println("==========================");
    }
}
