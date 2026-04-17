import java.util.*;

public class Cashier {
    Scanner sc = new Scanner(System.in);

    public void createBill() {
        List<Product> products = FileManager.loadProducts();

        if (products.isEmpty()) {
            System.out.println("No products available.");
            return;
        }

        Bill bill = new Bill();

        while (true) {
            System.out.println("\n--- Available Products ---");
            for (Product p : products) {
                p.displayProduct();
            }

            System.out.print("Enter Product ID (0 to finish): ");
            int id = sc.nextInt();

            if (id == 0) break;

            Product selected = null;

            for (Product p : products) {
                if (p.getId() == id) {
                    selected = p;
                    break;
                }
            }

            if (selected == null) {
                System.out.println("Product not found!");
                continue;
            }

            System.out.print("Enter quantity: ");
            int qty = sc.nextInt();

            if (qty > selected.getQuantity()) {
                System.out.println("Not enough stock!");
                continue;
            }

            CartItem item = new CartItem(selected, qty);
            bill.addItem(item);
        }

        bill.printBill();
    }
}