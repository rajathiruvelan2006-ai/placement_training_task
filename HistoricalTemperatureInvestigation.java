import java.util.Scanner;
import java.util.Stack;

public class HistoricalTemperatureInvestigation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] temperatures = new int[n];
        int[] result = new int[n];
        Stack<Integer> indices = new Stack<>();

        for (int i = 0; i < n; i++) {
            temperatures[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            while (!indices.isEmpty() && temperatures[i] > temperatures[indices.peek()]) {
                int index = indices.pop();
                result[index] = i - index;
            }
            indices.push(i);
        }

        for (int i = 0; i < n; i++) {
            System.out.print(result[i] + " ");
        }
        sc.close();
    }
}
