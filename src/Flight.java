import java.time.LocalDate;

public final class Flight {
    private final String flightNumber;
    private final String origin;
    private final String destination;
    private final LocalDate date;
    private int availableSeats;
    private final double price;

    public Flight(String flightNumber, String origin, String destination,
                  LocalDate date, int totalSeats, double price) {
        this.flightNumber = flightNumber;
        this.origin = origin;
        this.destination = destination;
        this.date = date;
        this.availableSeats = totalSeats;
        this.price = price;
    }

    // Getter (enkapsulasi)
    public String getFlightNumber() { return flightNumber; }
    public String getOrigin() { return origin; }
    public String getDestination() { return destination; }
    public LocalDate getDate() { return date; }
    public int getAvailableSeats() { return availableSeats; }
    public double getPrice() { return price; }

    // Business logic
    public boolean book(int seats) {
        if (seats <= availableSeats && seats > 0) {
            availableSeats -= seats;
            return true;
        }
        return false;
    }

    public boolean isAvailable() { return availableSeats > 0; }

    @Override
    public String toString() {
        return String.format("✈️ %s | %s → %s | %s | %d kursi | Rp%,.0f",
                flightNumber, origin, destination, date, availableSeats, price);
    }
}