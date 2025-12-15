import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.stream.Collectors;

public class TravelApp implements Searchable<Object> {
    private final List<Flight> availableFlights = new ArrayList<>();
    private final List<Hotel> availableHotels = new ArrayList<>();
    private final List<Reservation> reservations = new ArrayList<>();

    public TravelApp() {
        initSampleData();
    }

    private void initSampleData() {
        // ✈️ Sample data — bisa diperluas
        availableFlights.addAll(Arrays.asList(
            new Flight("GA101", "Jakarta", "Bali", LocalDate.of(2025, 12, 20), 120, 1_450_000.0),
            new Flight("SJ301", "Surabaya", "Jakarta", LocalDate.of(2025, 12, 21), 150, 920_000.0),
            new Flight("ID789", "Bali", "Yogyakarta", LocalDate.of(2025, 12, 22), 60, 1_200_000.0)
        ));

        availableHotels.addAll(Arrays.asList(
            new Hotel("HTL001", "Grand Bali Resort", "Bali", 50, 2_000_000.0),
            new Hotel("HTL002", "Jakarta Central Hotel", "Jakarta", 30, 1_500_000.0),
            new Hotel("HTL003", "Yogyakarta Heritage", "Yogyakarta", 25, 1_000_000.0)
        ));
    }

    // 🔍 Pencarian — menggunakan Lambda & Stream
    public List<Flight> searchFlights(String origin, String destination, LocalDate date) {
        return availableFlights.stream()
                .filter(f -> f.getOrigin().equalsIgnoreCase(origin) &&
                        f.getDestination().equalsIgnoreCase(destination) &&
                        f.getDate().equals(date) &&
                        f.isAvailable())
                .collect(Collectors.toList());
    }

    public List<Hotel> searchHotels(String location, LocalDate checkIn, LocalDate checkOut) {
        return availableHotels.stream()
                .filter(h -> h.getLocation().equalsIgnoreCase(location) && h.isAvailable())
                .collect(Collectors.toList());
    }

    // ✅ Pemesanan
    public FlightReservation bookFlight(Flight flight, String passengerName, int seats) {
        if (!ReservationUtility.isValidName(passengerName)) {
            throw new IllegalArgumentException("Nama penumpang tidak valid!");
        }
        if (seats <= 0 || seats > flight.getAvailableSeats()) {
            throw new IllegalArgumentException("Jumlah kursi tidak valid!");
        }

        if (flight.book(seats)) {
            int confNum = ReservationUtility.generateConfirmationNumber();
            FlightReservation res = new FlightReservation(confNum, flight, passengerName, seats);
            reservations.add(res);
            return res;
        }
        return null;
    }

    public HotelReservation bookHotel(Hotel hotel, String guestName, int rooms,
                                      LocalDate checkIn, LocalDate checkOut) {
        if (!ReservationUtility.isValidName(guestName)) {
            throw new IllegalArgumentException("Nama tamu tidak valid!");
        }
        if (rooms <= 0 || rooms > hotel.getAvailableRooms()) {
            throw new IllegalArgumentException("Jumlah kamar tidak valid!");
        }
        if (checkIn.isAfter(checkOut) || checkIn.equals(checkOut)) {
            throw new IllegalArgumentException("Check-in harus sebelum check-out!");
        }

        if (hotel.book(rooms)) {
            int confNum = ReservationUtility.generateConfirmationNumber();
            HotelReservation res = new HotelReservation(confNum, hotel, guestName, rooms, checkIn, checkOut);
            reservations.add(res);
            return res;
        }
        return null;
    }

    // ❌ Pembatalan — *Pattern Matching* (Java 16+)
    public boolean cancelReservation(int confirmationNumber) {
        Optional<Reservation> found = reservations.stream()
                .filter(r -> !r.isCancelled() && r.getConfirmationNumber() == confirmationNumber)
                .findFirst();

        if (found.isPresent()) {
            Reservation res = found.get();
            res.cancel();

            // 🔍 Pattern Matching dengan instanceof (Java 16+)
            if (res instanceof FlightReservation fr) {
                System.out.println("✈️ Penerbangan dibatalkan: " + fr.getFlight().getFlightNumber());
            } else if (res instanceof HotelReservation hr) {
                System.out.println("🏨 Hotel dibatalkan: " + hr.getHotel().getName());
            }
            return true;
        }
        return false;
    }

    // 👁️ Menampilkan semua pemesanan aktif
    public void displayAllReservations() {
        if (reservations.isEmpty()) {
            System.out.println("📭 Tidak ada pemesanan.");
            return;
        }
        System.out.println("\n📋 SEMUA PEMESANAN AKTIF:");
        System.out.println("=".repeat(50));
        reservations.stream()
                .filter(r -> !r.isCancelled())
                .forEach(Reservation::display);
    }

    // Implementasi interface Searchable
    @Override
    public List<Object> search(String origin, String destination, LocalDate date) {
        return new ArrayList<>(searchFlights(origin, destination, date));
    }

    @Override
    public List<Object> search(String location, LocalDate checkIn, LocalDate checkOut) {
        return new ArrayList<>(searchHotels(location, checkIn, checkOut));
    }

    // Getter untuk testing & debugging
    public List<Flight> getAvailableFlights() { return new ArrayList<>(availableFlights); }
    public List<Hotel> getAvailableHotels() { return new ArrayList<>(availableHotels); }
    public List<Reservation> getReservations() { return new ArrayList<>(reservations); }
}