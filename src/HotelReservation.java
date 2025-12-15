import java.time.LocalDate;

public final class HotelReservation extends Reservation {
    private final Hotel hotel;
    private final String guestName;
    private final int rooms;
    private final LocalDate checkIn;
    private final LocalDate checkOut;

    public HotelReservation(int confirmationNumber, Hotel hotel,
                            String guestName, int rooms,
                            LocalDate checkIn, LocalDate checkOut) {
        super(confirmationNumber);
        this.hotel = hotel;
        this.guestName = guestName;
        this.rooms = rooms;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }

    @Override
    public boolean book() { return hotel.book(rooms); }

    public Hotel getHotel() { return hotel; }
    public long getNights() {
        return java.time.temporal.ChronoUnit.DAYS.between(checkIn, checkOut);
    }
    public double getTotalPrice() {
        return hotel.getPricePerNight() * rooms * getNights();
    }

    @Override
    public void display() {
        System.out.printf("🏨 [%d] %s (%s) | %d kamar | %d malam | Rp%,.0f | %s%s%n",
                confirmationNumber, hotel.getName(), hotel.getLocation(),
                rooms, getNights(), getTotalPrice(), guestName,
                cancelled ? " ❌ DIBATALKAN" : "");
    }
}