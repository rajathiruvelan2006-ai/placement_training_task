import java.util.Scanner;

class Warehouse {
    int capacity;
    int currentStock;
    int successfulDeliveries = 0;
    int rejectedDeliveries = 0;

    Warehouse(int capacity, int currentStock) {
        this.capacity = capacity;
        this.currentStock = currentStock;
    }

    int getAvailableSpace() {
        return capacity - currentStock;
    }

    boolean addStock(int quantity) {
        if (quantity <= getAvailableSpace()) {
            currentStock += quantity;
            successfulDeliveries++;
            return true;
        }
        rejectedDeliveries++;
        return false;
    }

    boolean addStock(int boxes, int productsPerBox) {
        long total = (long) boxes * productsPerBox;
        if (total <= getAvailableSpace()) {
            currentStock += (int) total;
            successfulDeliveries++;
            return true;
        }
        rejectedDeliveries++;
        return false;
    }

    boolean addStock(int[] quantities) {
        long total = 0;
        for (int quantity : quantities) {
            total += quantity;
        }

        if (total <= getAvailableSpace()) {
            currentStock += (int) total;
            successfulDeliveries++;
            return true;
        }
        rejectedDeliveries++;
        return false;
    }

    void displaySummary() {
        System.out.println(currentStock);
        System.out.println(getAvailableSpace());
        System.out.println(successfulDeliveries + " " + rejectedDeliveries);
    }
}

public class WarehouseInventoryManager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int capacity = sc.nextInt();
        int stock = sc.nextInt();
        Warehouse warehouse = new Warehouse(capacity, stock);
        int deliveries = sc.nextInt();

        for (int i = 0; i < deliveries; i++) {
            int type = sc.nextInt();
            boolean accepted = false;

            switch (type) {
                case 1:
                    accepted = warehouse.addStock(sc.nextInt());
                    break;
                case 2:
                    int boxes = sc.nextInt();
                    int productsPerBox = sc.nextInt();
                    accepted = warehouse.addStock(boxes, productsPerBox);
                    break;
                case 3:
                    int count = sc.nextInt();
                    int[] quantities = new int[count];
                    for (int j = 0; j < count; j++) {
                        quantities[j] = sc.nextInt();
                    }
                    accepted = warehouse.addStock(quantities);
                    break;
            }

            System.out.println(accepted ? "Accepted" : "Rejected");
        }

        warehouse.displaySummary();
        sc.close();
    }
}
