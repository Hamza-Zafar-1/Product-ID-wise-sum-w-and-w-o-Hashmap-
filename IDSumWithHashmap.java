import java.util.HashMap;
import java.util.Map;

public class IDSumWithHashmap {
    public static void main(String[] args) {
        int[] inputIDs = {501, 502, 501, 505, 502, 501, 505};
        double[] inputValues = {10.50, 20.00, 5.25, 100.00, 15.00, 4.25, 50.00};

        HashMap<Integer, Double> idTotals = new HashMap<>();

        for (int i = 0; i < inputIDs.length; i++) {
            int currentID = inputIDs[i];
            double currentValue = inputValues[i];
            double existingSum = idTotals.getOrDefault(currentID, 0.0);
            
            idTotals.put(currentID, existingSum + currentValue);
        }

        System.out.println("ID-Wise Aggregation (Using HashMap):");
        System.out.println("====================================");
        
        for (Map.Entry<Integer, Double> entry : idTotals.entrySet()) {
            System.out.printf("ID: %d | Total Sum: %.2f%n", 
                              entry.getKey(), entry.getValue());
        }
    }
}