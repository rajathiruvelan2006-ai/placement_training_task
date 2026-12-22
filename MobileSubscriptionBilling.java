import java.util.Scanner;

class MobileSubscription {
    String customerName;
    int dataAllowance;
    int callingAllowance;

    MobileSubscription() {
        this("Guest", 20, 100);
    }

    MobileSubscription(String customerName) {
        this(customerName, 20, 100);
    }

    MobileSubscription(String customerName, int dataAllowance) {
        this(customerName, dataAllowance, 100);
    }

    MobileSubscription(String customerName, int dataAllowance, int callingAllowance) {
        this.customerName = customerName;
        this.dataAllowance = dataAllowance;
        this.callingAllowance = callingAllowance;
    }

    double calculateSubscriptionCharge() {
        return 99 + (dataAllowance * 10) + (callingAllowance * 0.50);
    }

    double calculateExtraCharge(int dataUsed, int minutesUsed) {
        double extra = 0;
        if (dataUsed > dataAllowance) {
            extra += (dataUsed - dataAllowance) * 15;
        }
        if (minutesUsed > callingAllowance) {
            extra += minutesUsed - callingAllowance;
        }
        return extra;
    }

    double calculateFinalBill(int dataUsed, int minutesUsed) {
        return calculateSubscriptionCharge() + calculateExtraCharge(dataUsed, minutesUsed);
    }

    void displaySubscription() {
        System.out.println(customerName);
        System.out.println(dataAllowance + " " + callingAllowance);
    }
}

public class MobileSubscriptionBilling {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int type = sc.nextInt();
        MobileSubscription subscription;

        switch (type) {
            case 1:
                subscription = new MobileSubscription();
                break;
            case 2:
                subscription = new MobileSubscription(sc.next());
                break;
            case 3:
                String name = sc.next();
                int dataAllowance = sc.nextInt();
                subscription = new MobileSubscription(name, dataAllowance);
                break;
            case 4:
                String customerName = sc.next();
                int customDataAllowance = sc.nextInt();
                int callingAllowance = sc.nextInt();
                subscription = new MobileSubscription(
                        customerName, customDataAllowance, callingAllowance);
                break;
            default:
                throw new IllegalArgumentException("Unknown subscription type: " + type);
        }

        int dataUsed = sc.nextInt();
        int minutesUsed = sc.nextInt();

        subscription.displaySubscription();
        System.out.printf("%.2f%n", subscription.calculateSubscriptionCharge());
        System.out.printf("%.2f%n", subscription.calculateExtraCharge(dataUsed, minutesUsed));
        System.out.printf("%.2f%n", subscription.calculateFinalBill(dataUsed, minutesUsed));
        sc.close();
    }
}
