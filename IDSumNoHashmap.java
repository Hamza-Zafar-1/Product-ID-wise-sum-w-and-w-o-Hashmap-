import java.util.ArrayList;
import java.util.List;

class Record {
    int id;
    double sum;

    Record(int id, double sum) {
        this.id = id;
        this.sum = sum;
    }
}

public class IDSumNoHashmap {
    public static void main(String[] args) {
        int[] inputIDs = {501, 502, 501, 505, 502, 501, 505};
        double[] inputValues = {10.50, 20.00, 5.25, 100.00, 15.00, 4.25, 50.00};

        List<Record> aggregatedResults = new ArrayList<>();
        for (int i = 0; i < inputIDs.length; i++) {
            int currentID = inputIDs[i];
            double currentValue = inputValues[i];
            boolean idExists = false;
            for (Record record : aggregatedResults) {
                if (record.id == currentID) {
                    record.sum += currentValue;
                    idExists = true;
                    break; 
                }
            }

            if (!idExists) {
                aggregatedResults.add(new Record(currentID, currentValue));
            }
        }

        System.out.println("ID-Wise Aggregation Results:");
        System.out.println("============================");
        for (Record r : aggregatedResults) {
            System.out.printf("ID: %d | Total Sum: %.2f%n", r.id, r.sum);
        }
    }
}
