public sealed abstract class Reservation implements Bookable
        permits FlightReservation, HotelReservation {

    protected final int confirmationNumber;
    protected boolean cancelled = false;

    public Reservation(int confirmationNumber) {
        this.confirmationNumber = confirmationNumber;
    }

    @Override
    public void cancel() { this.cancelled = true; }

    public boolean isCancelled() { return cancelled; }
    public int getConfirmationNumber() { return confirmationNumber; }

    public abstract void display();
}