import java.util.Scanner;

public class InternationalArtExhibition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[][] artwork = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                artwork[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int temp = artwork[i][j];
                artwork[i][j] = artwork[j][i];
                artwork[j][i] = temp;
            }
        }

        for (int i = 0; i < n; i++) {
            int left = 0;
            int right = n - 1;

            while (left < right) {
                int temp = artwork[i][left];
                artwork[i][left] = artwork[i][right];
                artwork[i][right] = temp;
                left++;
                right--;
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(artwork[i][j] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}
