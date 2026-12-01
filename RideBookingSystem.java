import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Scanner;

public class RideBookingSystem {
    private static ArrayList<Ride> rides = new ArrayList<Ride>();
    private static HashMap<Integer, Passenger> passengers =
            new HashMap<Integer, Passenger>();
    private static HashSet<Integer> bookingIds = new HashSet<Integer>();
    private static Scanner sc = new Scanner(System.in);

    private static int nextPassengerId = 101;
    private static int nextBookingId = 1001;

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\\n===== RIDE BOOKING SYSTEM =====");
            System.out.println("1. Add Passenger");
            System.out.println("2. Book a Ride");
            System.out.println("3. View All Rides");
            System.out.println("4. Search Booking by ID");
            System.out.println("5. Cancel a Ride");
            System.out.println("6. View All Passengers");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            while (!sc.hasNextInt()) {
                System.out.print("Please enter a number: ");
                sc.next();
            }
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addPassenger();
                    break;
                case 2:
                    bookRide();
                    break;
                case 3:
                    viewAllRides();
                    break;
                case 4:
                    searchBooking();
                    break;
                case 5:
                    cancelRide();
                    break;
                case 6:
                    viewPassengers();
                    break;
                case 0:
                    System.out.println("Thank you for using Ride Booking System!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);

        sc.close();
    }

    private static void addPassenger() {
        System.out.print("Enter passenger name: ");
        String name = sc.nextLine();

        System.out.print("Enter phone number: ");
        String phone = sc.nextLine();

        Passenger passenger = new Passenger(nextPassengerId++, name, phone);
        passengers.put(passenger.getPassengerId(), passenger);

        System.out.println("Passenger added successfully.");
        System.out.println(passenger);
    }

    private static void bookRide() {
        if (passengers.isEmpty()) {
            System.out.println("Please add a passenger first.");
            return;
        }

        System.out.println("\\nAvailable passengers:");
        viewPassengers();
        System.out.print("Enter passenger ID: ");
        int passengerId = sc.nextInt();
        sc.nextLine();

        Passenger passenger = passengers.get(passengerId);
        if (passenger == null) {
            System.out.println("Passenger not found.");
            return;
        }

        System.out.print("Enter pickup location: ");
        String pickup = sc.nextLine();

        System.out.print("Enter destination: ");
        String destination = sc.nextLine();

        System.out.print("Enter fare (Rs.): ");
        while (!sc.hasNextDouble()) {
            System.out.print("Enter a valid fare: ");
            sc.next();
        }
        double fare = sc.nextDouble();
        sc.nextLine();

        if (fare < 0) {
            System.out.println("Fare cannot be negative.");
            return;
        }

        Ride ride = new Ride(nextBookingId++, passenger, pickup,
                             destination, fare);
        rides.add(ride);
        bookingIds.add(ride.getBookingId());

        System.out.println("\\nRide booked successfully!");
        System.out.println(ride);
    }

    private static void viewAllRides() {
        if (rides.isEmpty()) {
            System.out.println("No rides found.");
            return;
        }

        System.out.println("\\n===== ALL RIDES =====");
        Iterator<Ride> iterator = rides.iterator();
        while (iterator.hasNext()) {
            System.out.println("--------------------");
            System.out.println(iterator.next());
        }
    }

    private static void searchBooking() {
        System.out.print("Enter booking ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (!bookingIds.contains(id)) {
            System.out.println("Booking ID not found.");
            return;
        }

        for (Ride ride : rides) {
            if (ride.getBookingId() == id) {
                System.out.println(ride);
                return;
            }
        }
    }

    private static void cancelRide() {
        System.out.print("Enter booking ID to cancel: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Ride ride : rides) {
            if (ride.getBookingId() == id) {
                if ("CANCELLED".equals(ride.getStatus())) {
                    System.out.println("This ride is already cancelled.");
                } else {
                    ride.cancel();
                    System.out.println("Ride cancelled successfully.");
                }
                return;
            }
        }
        System.out.println("Booking ID not found.");
    }

    private static void viewPassengers() {
        if (passengers.isEmpty()) {
            System.out.println("No passengers found.");
            return;
        }

        System.out.println("\\n===== PASSENGERS =====");
        for (Map.Entry<Integer, Passenger> entry : passengers.entrySet()) {
            System.out.println(entry.getValue());
        }
    }
}
