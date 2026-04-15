import java.util.Scanner;

class Bus {
    int busNo;
    boolean[] seats;

    Bus(int busNo, int totalSeats) {
        this.busNo = busNo;
        seats = new boolean[totalSeats]; // false = empty, true = booked
    }

    void displaySeats() {
        System.out.println("\nBus " + busNo + " Seat Status:");
        for (int i = 0; i < seats.length; i++) {
            if (seats[i]) {
                System.out.print("[X] "); // booked
            } else {
                System.out.print("[" + (i + 1) + "] "); // available
            }
        }
        System.out.println();
    }

    void bookSeat(int seatNo) {
        if (seatNo < 1 || seatNo > seats.length) {
            System.out.println("Invalid seat number!");
        } else if (seats[seatNo - 1]) {
            System.out.println("Seat already booked!");
        } else {
            seats[seatNo - 1] = true;
            System.out.println("Seat " + seatNo + " booked successfully!");
        }
    }

    void cancelSeat(int seatNo) {
        if (seatNo < 1 || seatNo > seats.length) {
            System.out.println("Invalid seat number!");
        } else if (!seats[seatNo - 1]) {
            System.out.println("Seat already empty!");
        } else {
            seats[seatNo - 1] = false;
            System.out.println("Seat " + seatNo + " cancelled successfully!");
        }
    }
}

public class BusReservationSystem {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Create multiple buses
        Bus bus1 = new Bus(101, 10);
        Bus bus2 = new Bus(102, 10);

        Bus[] buses = {bus1, bus2};

        while (true) {
            System.out.println("\n===== Bus Reservation System =====");
            System.out.println("1. View Seats");
            System.out.println("2. Book Seat");
            System.out.println("3. Cancel Seat");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            System.out.print("Enter Bus Number (101 / 102): ");
            int busNo = sc.nextInt();

            Bus selectedBus = null;
            for (Bus b : buses) {
                if (b.busNo == busNo) {
                    selectedBus = b;
                    break;
                }
            }

            if (selectedBus == null) {
                System.out.println("Invalid Bus Number!");
                continue;
            }

            switch (choice) {
                case 1:
                    selectedBus.displaySeats();
                    break;

                case 2:
                    System.out.print("Enter seat number to book: ");
                    int seatBook = sc.nextInt();
                    selectedBus.bookSeat(seatBook);
                    break;

                case 3:
                    System.out.print("Enter seat number to cancel: ");
                    int seatCancel = sc.nextInt();
                    selectedBus.cancelSeat(seatCancel);
                    break;

                case 4:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}