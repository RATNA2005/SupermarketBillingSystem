import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Admin admin = new Admin();
        Cashier cashier = new Cashier();

        while (true) {
            System.out.println("\n===== SUPERMARKET BILLING SYSTEM =====");
            System.out.println("1. Admin");
            System.out.println("2. Cashier");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    // ADMIN MENU
                    while (true) {
                        System.out.println("\n--- ADMIN MENU ---");
                        System.out.println("1. Add Product");
                        System.out.println("2. View Products");
                        System.out.println("3. Back");
                        System.out.print("Enter choice: ");

                        int adminChoice = sc.nextInt();

                        switch (adminChoice) {
                            case 1:
                                admin.addProduct();
                                break;

                            case 2:
                                admin.viewProducts();
                                break;

                            case 3:
                                System.out.println("Returning to main menu...");
                                break;

                            default:
                                System.out.println("Invalid choice!");
                                continue;
                        }
                        if (adminChoice == 3) break;
                    }
                    break;

                case 2:
                    // CASHIER MENU
                    cashier.createBill();
                    break;

                case 3:
                    System.out.println("Exiting system...");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}