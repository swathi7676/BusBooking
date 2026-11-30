import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Seat[] seats = new Seat[5];

        for (int i = 0; i < seats.length; i++) {
            seats[i] = new Seat(i + 1);
        }

        while (true) {
            System.out.println("\n=== Bus Booking ===");
            System.out.println("1. Show seats");
            System.out.println("2. Book a seat");
            System.out.println("3. Cancel a booking");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice = input.nextInt();
            input.nextLine(); // Consume the Enter key

            if (choice == 1) {
                for (Seat seat : seats) {
                    if (seat.isBooked()) {
                        System.out.println(
                            "Seat " + seat.getSeatNumber()
                            + ": Booked by " + seat.getPassengerName()
                        );
                    } else {
                        System.out.println(
                            "Seat " + seat.getSeatNumber() + ": Available"
                        );
                    }
                }
            } else if (choice == 2) {
                System.out.print("Enter seat number (1-5): ");
                int number = input.nextInt();
                input.nextLine();

                if (number < 1 || number > seats.length) {
                    System.out.println("Invalid seat number.");
                    continue;
                }

                System.out.print("Enter passenger name: ");
                String name = input.nextLine();

                Passenger passenger = new Passenger(name);

                if (seats[number - 1].book(passenger)) {
                    System.out.println("Seat booked successfully!");
                } else {
                    System.out.println("That seat is already booked.");
                }
            } else if (choice == 3) {
                System.out.print("Enter the seat number to cancel (1-5): ");
                int number = input.nextInt();
                input.nextLine();

                if (number < 1 || number > seats.length) {
                    System.out.println("Invalid seat number.");
                } else if (!seats[number - 1].isBooked()) {
                    System.out.println("That seat is not booked.");
                } else {
                    seats[number - 1].cancelBooking();
                    System.out.println("Booking cancelled.");
                }
            } else if (choice == 4) {
                System.out.println("Goodbye!");
                break;
            } else {
                System.out.println("Choose 1, 2, 3, or 4.");
            }
        }

        input.close();
    }
}