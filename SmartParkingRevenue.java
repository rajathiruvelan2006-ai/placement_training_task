import java.util.Scanner;

public class SmartParkingRevenue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int upToTwoHours = 0;
        int upToFiveHours = 0;
        int overFiveHours = 0;
        long totalRevenue = 0;

        for (int i = 0; i < n; i++) {
            int hours = sc.nextInt();
            if (hours <= 2) {
                upToTwoHours++;
                totalRevenue += 30;
            } else if (hours <= 5) {
                upToFiveHours++;
                totalRevenue += 50;
            } else {
                overFiveHours++;
                totalRevenue += 100;
            }
        }

        System.out.println(upToTwoHours + " " + upToFiveHours + " " + overFiveHours);
        System.out.println(totalRevenue);
        sc.close();
    }
}
