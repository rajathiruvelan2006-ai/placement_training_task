import java.util.Scanner;

class TravelExpense {
    double calculateExpense(int distance) {
        return distance * 12;
    }

    double calculateExpense(int distance, int days) {
        return (distance * 12) + (days * 1500);
    }

    double calculateExpense(int distance, int days, int persons) {
        return (distance * 12) + (days * 1500) + (persons * days * 500);
    }

    double calculateDiscount(double amount) {
        if (amount >= 10000) {
            return amount * 0.10;
        }
        return 0;
    }

    double calculateFinalAmount(double amount) {
        return amount - calculateDiscount(amount);
    }
}

public class TravelExpenseCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TravelExpense expense = new TravelExpense();

        int type = sc.nextInt();
        double amount = 0;

        switch (type) {
            case 1:
                amount = expense.calculateExpense(sc.nextInt());
                break;
            case 2:
                int distance = sc.nextInt();
                int days = sc.nextInt();
                amount = expense.calculateExpense(distance, days);
                break;
            case 3:
                int groupDistance = sc.nextInt();
                int groupDays = sc.nextInt();
                int persons = sc.nextInt();
                amount = expense.calculateExpense(groupDistance, groupDays, persons);
                break;
        }

        double discount = expense.calculateDiscount(amount);
        double total = expense.calculateFinalAmount(amount);

        System.out.printf("%.2f%n", amount);
        System.out.printf("%.2f%n", discount);
        System.out.printf("%.2f%n", total);
        sc.close();
    }
}
