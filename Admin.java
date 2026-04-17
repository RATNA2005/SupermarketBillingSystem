import java.util.*;

public class Admin {
    Scanner sc = new Scanner(System.in);

    public void addProduct() {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();

        Product product = new Product(id, name, price, quantity);
        FileManager.saveProduct(product);
    }

    public void viewProducts() {
        List<Product> products = FileManager.loadProducts();

        if (products.isEmpty()) {
            System.out.println("No products available.");
            return;
        }

        System.out.println("\n--- Product List ---");
        for (Product p : products) {
            p.displayProduct();
        }
    }
}