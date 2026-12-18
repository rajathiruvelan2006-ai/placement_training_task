import java.util.Locale;
import java.util.Scanner;

public class SalesAboveAverage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] sales = new int[n];
        long sum = 0;

        for (int i = 0; i < n; i++) {
            sales[i] = sc.nextInt();
            sum += sales[i];
        }

        double average = (double) sum / n;
        int count = 0;
        long aboveAverageSum = 0;

        for (int sale : sales) {
            if (sale > average) {
                count++;
                aboveAverageSum += sale;
            }
        }

        System.out.printf(Locale.US, "%.2f %d %d%n", average, count, aboveAverageSum);
        sc.close();
    }
}
