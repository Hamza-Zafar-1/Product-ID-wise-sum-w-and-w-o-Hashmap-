import java.util.HashMap;
import java.util.Map;

public class ProductWithHashmap {
    public static void main(String[] args) {
        String[] products = {"Laptop", "Mouse", "Laptop", "Keyboard", "Mouse", "Laptop"};
        double[] prices = {1200.00, 25.50, 1200.00, 45.00, 25.50, 1200.00};
        HashMap<String, Double> productSums = new HashMap<>();

        // 2. Process the data
        for (int i = 0; i < products.length; i++) {
            String name = products[i];
            double price = prices[i];
            double currentTotal = productSums.getOrDefault(name, 0.0);
            productSums.put(name, currentTotal + price);
        }

        System.out.println("Product-wise Summation (With HashMap):");
        System.out.println("---------------------------------------");
        for (Map.Entry<String, Double> entry : productSums.entrySet()) {
            System.out.printf("Product: %-10s | Total Sales: $%.2f%n", 
                              entry.getKey(), entry.getValue());
        }
    }
}