import java.util.Scanner;

public class Mbps {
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
        double avg = calculatedAverage(testResult, failedCount);
        System.out.println("Succes test average: " + avg);
        String status = determineStatus(avg);
        System.out.println("Status: "+ status);
        sc.close();
    }

    static double calculatedAverage(double[] testResult, int failedCount) {
        double total = 0;
        int succesCount = testResult.length - failedCount;
        for (double value : testResult) {
            total += value;
        }
        if (succesCount == 0) {
            return 0;
        }
        return total / succesCount;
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
