import java.util.Scanner;

public class WarehouseWeightInspection {

    static void inspect(int[] weights, int index, int limit, int count, long total) {
        if (index == weights.length) {
            System.out.println(count);
            System.out.println(total);
            return;
        }

        if (weights[index] > limit) {
            inspect(weights, index + 1, limit, count + 1, total + weights[index]);
        } else {
            inspect(weights, index + 1, limit, count, total);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] weights = new int[n];
        for (int i = 0; i < n; i++) {
            weights[i] = sc.nextInt();
        }
        int w = sc.nextInt();

        inspect(weights, 0, w, 0, 0L);
        sc.close();
    }
}
