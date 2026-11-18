import java.util.InputMismatchException;
import java.util.Scanner;

public class RailwayReservationSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Reservation reservation = new Reservation(5); // Example: 5 seats

        try {
            reservation.displaySeats();
            System.out.print("\nEnter seat number to reserve (1 to 5): ");
            int seatNumber = scanner.nextInt();
            reservation.reserveSeat(seatNumber);
        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter a valid integer for seat number.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (SeatAlreadyBookedException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("\nTransaction completed.");
            reservation.displaySeats();
        }
        scanner.close();
    }
}

// Custom exception for already booked seats
class SeatAlreadyBookedException extends Exception {
    public SeatAlreadyBookedException(String message) {
        super(message);
    }
}

// Reservation class
class Reservation {
    private boolean[] seats; // true = booked, false = available
    private int totalSeats;

    public Reservation(int totalSeats) {
        if (totalSeats <= 0) {
            throw new IllegalArgumentException("Total seats must be greater than zero.");
        }
        this.totalSeats = totalSeats;
        // Size is totalSeats + 1 to easily map 1-indexed seats (1 to totalSeats)
        this.seats = new boolean[totalSeats + 1];
    }

    // Method to reserve a seat
    public void reserveSeat(int seatNumber) throws SeatAlreadyBookedException {
        // Validate seat number
        if (seatNumber < 1 || seatNumber > totalSeats) {
            throw new IllegalArgumentException("Invalid seat number. Seat numbers range from 1 to " + totalSeats);
        }

        // Check if seat is already booked
        if (seats[seatNumber]) {
            throw new SeatAlreadyBookedException("Seat " + seatNumber + " is already booked.");
        }

        // Book the seat
        seats[seatNumber] = true;
        System.out.println("Seat " + seatNumber + " successfully reserved.");
    }

    // Display seat status
    public void displaySeats() {
        System.out.println("\nSeat Status:");
        // Start loop from 1 to avoid showing the dummy 0th index item
        for (int i = 1; i <= totalSeats; i++) {
            System.out.println("Seat " + i + ": " + (seats[i] ? "Booked" : "Available"));
        }
    }
}
