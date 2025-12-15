public final class FlightReservation extends Reservation {
    private final Flight flight;
    private final String passengerName;
    private final int seats;

    public FlightReservation(int confirmationNumber, Flight flight,
                             String passengerName, int seats) {
        super(confirmationNumber);
        this.flight = flight;
        this.passengerName = passengerName;
        this.seats = seats;
    }

    @Override
    public boolean book() { return flight.book(seats); }

    public Flight getFlight() { return flight; }
    public String getPassengerName() { return passengerName; }
    public int getSeats() { return seats; }
    public double getTotalPrice() { return flight.getPrice() * seats; }

    @Override
    public void display() {
        System.out.printf("✈️ [%d] %s | %s → %s | %d kursi | Rp%,.0f | %s%s%n",
                confirmationNumber, flight.getFlightNumber(),
                flight.getOrigin(), flight.getDestination(),
                seats, getTotalPrice(), passengerName,
                cancelled ? " ❌ DIBATALKAN" : "");
    }
}