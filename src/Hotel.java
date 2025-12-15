import java.time.LocalDate;

public final class Hotel {
    private final String hotelId;
    private final String name;
    private final String location;
    private int availableRooms;
    private final double pricePerNight;

    public Hotel(String hotelId, String name, String location,
                 int totalRooms, double pricePerNight) {
        this.hotelId = hotelId;
        this.name = name;
        this.location = location;
        this.availableRooms = totalRooms;
        this.pricePerNight = pricePerNight;
    }

    // Getter
    public String getHotelId() { return hotelId; }
    public String getName() { return name; }
    public String getLocation() { return location; }
    public int getAvailableRooms() { return availableRooms; }
    public double getPricePerNight() { return pricePerNight; }

    // Business logic
    public boolean book(int rooms) {
        if (rooms <= availableRooms && rooms > 0) {
            availableRooms -= rooms;
            return true;
        }
        return false;
    }

    public boolean isAvailable() { return availableRooms > 0; }

    @Override
    public String toString() {
        return String.format("🏨 %s | %s | %s | %d kamar | Rp%,.0f/malam",
                hotelId, name, location, availableRooms, pricePerNight);
    }
}