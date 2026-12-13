import java.util.Scanner;

public class Internet {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] testResult = new double[5];
        int failedCount = 0;

        for (int i = 0; i < testResult.length; i++) {
            System.out.print("Test " + (i + 1) + "(Mbps): ");
            testResult[i] = sc.nextDouble();
            if (testResult[i] == 0) {
                failedCount++;
            }
        }

        System.out.println("Failed tests: " + failedCount);
        double avg = calculateAverage(testResult, failedCount);
        System.out.println("Success test average: " + avg);
        String status = determineStatus(avg);
        System.out.println("Status: "+ status);
        sc.close();
    }

    static double calculateAverage(double[] testResult, int failedCount) {
        double total = 0;
        int successCount = testResult.length - failedCount;
        for (double value : testResult) {
            total += value;
        }
        if (successCount == 0) {
            return 0;
        }
        return total / successCount;
    }

    static String determineStatus(double average) {
        String status = " ";
        if (average<20) {
            status = "NOT ACCEPTABLE";
        } else {
            status = "ACCEPTABLE";
        }
        return  status;
    }
}