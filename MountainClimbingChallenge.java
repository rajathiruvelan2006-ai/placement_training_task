import java.util.*;

public class MountainClimbingChallenge {
    static long[] memo = new long[46];

    public static long countWays(int n) {
        if (n <= 2) return n;
        if (memo[n] != -1) return memo[n];
        return memo[n] = countWays(n - 1) + countWays(n - 2);
    }

    public static void main(String[] args) {
        Arrays.fill(memo, -1);
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(countWays(n));
    }
}
