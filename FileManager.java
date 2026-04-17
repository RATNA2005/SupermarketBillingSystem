import java.io.*;
import java.util.*;

public class FileManager {

    // Save product to file
    public static void saveProduct(Product product) {
        try {
            FileWriter fw = new FileWriter("products.txt", true);
            fw.write(product.toFileString() + "\n");
            fw.close();
            System.out.println("Product saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving product.");
        }
    }

    // Read all products from file
    public static List<Product> loadProducts() {
        List<Product> productList = new ArrayList<>();

        try {
            BufferedReader br = new BufferedReader(new FileReader("products.txt"));
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                int id = Integer.parseInt(data[0]);
                String name = data[1];
                double price = Double.parseDouble(data[2]);
                int quantity = Integer.parseInt(data[3]);

                productList.add(new Product(id, name, price, quantity));
            }

            br.close();
        } catch (IOException e) {
            System.out.println("No products found.");
        }

        return productList;
    }
}