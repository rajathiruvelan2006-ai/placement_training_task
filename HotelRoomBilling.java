import java.util.Locale;
import java.util.Scanner;

abstract class HotelRoom {
    int nights;

    HotelRoom(int nights) {
        this.nights = nights;
    }

    abstract double calculateRoomCharge();

    abstract double calculateDiscount();

    double calculateFinalAmount() {
        return calculateRoomCharge() - calculateDiscount();
    }
}

class StandardRoom extends HotelRoom {
    StandardRoom(int nights) {
        super(nights);
    }

    @Override
    double calculateRoomCharge() {
        return nights * 1500;
    }

    @Override
    double calculateDiscount() {
        if (nights >= 5) {
            return calculateRoomCharge() * 0.10;
        }
        return 0;
    }
}

class DeluxeRoom extends HotelRoom {
    DeluxeRoom(int nights) {
        super(nights);
    }

    @Override
    double calculateRoomCharge() {
        return nights * 2500;
    }

    @Override
    double calculateDiscount() {
        if (nights >= 4) {
            return calculateRoomCharge() * 0.15;
        }
        return 0;
    }
}

class LuxurySuite extends HotelRoom {
    LuxurySuite(int nights) {
        super(nights);
    }

    @Override
    double calculateRoomCharge() {
        return nights * 5000;
    }

    @Override
    double calculateDiscount() {
        if (nights >= 3) {
            return calculateRoomCharge() * 0.20;
        }
        return 0;
    }
}

public class HotelRoomBilling {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int choice = sc.nextInt();
        int nights = sc.nextInt();

        HotelRoom room;
        if (choice == 1) {
            room = new StandardRoom(nights);
        } else if (choice == 2) {
            room = new DeluxeRoom(nights);
        } else {
            room = new LuxurySuite(nights);
        }

        System.out.printf(Locale.US, "%.2f%n", room.calculateRoomCharge());
        System.out.printf(Locale.US, "%.2f%n", room.calculateDiscount());
        System.out.printf(Locale.US, "%.2f%n", room.calculateFinalAmount());
        sc.close();
    }
}
