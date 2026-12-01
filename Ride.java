public class Ride {
    private int bookingId;
    private Passenger passenger;
    private String pickup;
    private String destination;
    private double fare;
    private String status;

    public Ride(int bookingId, Passenger passenger, String pickup,
                String destination, double fare) {
        this.bookingId = bookingId;
        this.passenger = passenger;
        this.pickup = pickup;
        this.destination = destination;
        this.fare = fare;
        this.status = "BOOKED";
    }

    public int getBookingId() {
        return bookingId;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public String getStatus() {
        return status;
    }

    public void cancel() {
        status = "CANCELLED";
    }

    @Override
    public String toString() {
        return "Booking ID: " + bookingId
                + "\n" + passenger
                + "\nPickup: " + pickup
                + "\nDestination: " + destination
                + "\nFare: Rs. " + String.format("%.2f", fare)
                + "\nStatus: " + status;
    }
}
