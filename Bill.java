import java.util.*;

public class Bill {
    private static int billCounter = 1;   // static concept
    private int billNo;
    private List<CartItem> items;

    private static double TAX_RATE = 0.10;  // 10% tax

    public Bill() {
        this.billNo = billCounter++;
        this.items = new ArrayList<>();
    }

    public void addItem(CartItem item) {
        items.add(item);
    }

    public double calculateTotal() {
        double total = 0;
        for (CartItem item : items) {
            total += item.getTotalPrice();
        }
        return total;
    }

    public double calculateTax() {
        return calculateTotal() * TAX_RATE;
    }

    public double finalAmount() {
        return calculateTotal() + calculateTax();
    }

    public void printBill() {
        System.out.println("\n===== BILL RECEIPT =====");
        System.out.println("Bill No: " + billNo);

        for (CartItem item : items) {
            item.displayItem();
        }

        System.out.println("------------------------");
        System.out.println("Total: ₹" + calculateTotal());
        System.out.println("Tax: ₹" + calculateTax());
        System.out.println("Final Amount: ₹" + finalAmount());
        System.out.println("========================");
    }
}