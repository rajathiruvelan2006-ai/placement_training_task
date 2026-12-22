import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class MountainSignalTransmission {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] signals = new int[n];

        for (int i = 0; i < n; i++) {
            signals[i] = sc.nextInt();
        }

        List<Integer> leaders = new ArrayList<>();
        int maximumToRight = Integer.MIN_VALUE;
        for (int i = n - 1; i >= 0; i--) {
            if (signals[i] > maximumToRight) {
                leaders.add(signals[i]);
                maximumToRight = signals[i];
            }
        }

        Collections.reverse(leaders);
        StringBuilder output = new StringBuilder();
        for (int i = 0; i < leaders.size(); i++) {
            if (i > 0) {
                output.append(' ');
            }
            output.append(leaders.get(i));
        }

        System.out.println(output);
        System.out.println(leaders.size());
        sc.close();
    }
}
