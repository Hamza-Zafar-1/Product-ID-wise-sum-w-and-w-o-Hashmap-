import java.util.ArrayList;
import java.util.List;

class ProductData {
    String name;
    double totalSum;

    ProductData(String name, double amount) {
        this.name = name;
        this.totalSum = amount;
    }
}

public class ProductNoHashmap {
    public static void main(String[] args) {
        String[] inputProducts = {"Laptop", "Mouse", "Laptop", "Keyboard", "Mouse", "Laptop"};
        double[] inputPrices = {1200.00, 25.50, 1200.00, 45.00, 25.50, 1200.00};
        List<ProductData> resultList = new ArrayList<>();

        for (int i = 0; i < inputProducts.length; i++) {
            String currentName = inputProducts[i];
            double currentPrice = inputPrices[i];
            
            boolean alreadyExists = false;
            for (ProductData data : resultList) {
                if (data.name.equalsIgnoreCase(currentName)) {
                    // If found, add the price to the existing total
                    data.totalSum += currentPrice;
                    alreadyExists = true;
                    break;
                }
            }

            if (!alreadyExists) {
                resultList.add(new ProductData(currentName, currentPrice));
            }
        }

        System.out.println("Product-wise Summation (Without HashMap):");
        System.out.println("------------------------------------------");
        for (ProductData item : resultList) {
            System.out.printf("Product: %-10s | Total Sales: $%.2f%n", item.name, item.totalSum);
        }
    }
}