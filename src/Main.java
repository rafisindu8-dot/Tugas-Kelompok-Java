import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TravelApp app = new TravelApp();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("==================================");
        System.out.println("✈️  SELAMAT DATANG DI TRAVEL APP  🏨");
        System.out.println("==================================\n");

        while (running) {
            try {
                System.out.println("""
                        📋 MENU UTAMA:
                        1. Cari Penerbangan
                        2. Cari Hotel
                        3. Pesan Penerbangan
                        4. Pesan Hotel
                        5. Batalkan Reservasi
                        6. Lihat Semua Pemesanan
                        0. Keluar
                        """);

                int choice = ReservationUtility.readInt(scanner, "Pilih menu (0-6): ");

                switch (choice) {
                    case 1 -> searchFlights(app, scanner);
                    case 2 -> searchHotels(app, scanner);
                    case 3 -> bookFlight(app, scanner);
                    case 4 -> bookHotel(app, scanner);
                    case 5 -> cancelReservation(app, scanner);
                    case 6 -> app.displayAllReservations();
                    case 0 -> {
                        System.out.println("👋 Terima kasih telah menggunakan Travel App!");
                        running = false;
                    }
                    default -> System.out.println("⚠️ Pilihan tidak valid. Silakan coba lagi.");
                }
            } catch (Exception e) {
                System.err.println("❌ Terjadi kesalahan: " + e.getMessage());
                System.out.println("📌 Silakan coba lagi.");
            }
            System.out.println();
        }
        scanner.close();
    }

    // ─── Implementasi menu ─────────────────────────────────────────────────

    private static void searchFlights(TravelApp app, Scanner sc) {
        try {
            String origin = ReservationUtility.readString(sc, "Masukkan kota asal: ");
            String dest = ReservationUtility.readString(sc, "Masukkan kota tujuan: ");
            String dateStr = ReservationUtility.readString(sc, "Masukkan tanggal (yyyy-MM-dd): ");
            LocalDate date = LocalDate.parse(dateStr);
            int passengers = ReservationUtility.readInt(sc, "Jumlah penumpang: ");

            List<Flight> results = app.searchFlights(origin, dest, date);
            if (results.isEmpty()) {
                System.out.println("📭 Tidak ada penerbangan tersedia.");
            } else {
                System.out.println("\n✅ Penerbangan ditemukan:");
                for (int i = 0; i < results.size(); i++) {
                    System.out.printf("%d. %s%n", i + 1, results.get(i));
                }
            }
        } catch (DateTimeParseException e) {
            System.out.println("⚠️ Format tanggal salah. Gunakan yyyy-MM-dd (contoh: 2025-12-20).");
        }
    }

    private static void searchHotels(TravelApp app, Scanner sc) {
        try {
            String location = ReservationUtility.readString(sc, "Masukkan kota tujuan: ");
            String inStr = ReservationUtility.readString(sc, "Check-in (yyyy-MM-dd): ");
            String outStr = ReservationUtility.readString(sc, "Check-out (yyyy-MM-dd): ");
            LocalDate checkIn = LocalDate.parse(inStr);
            LocalDate checkOut = LocalDate.parse(outStr);
            int guests = ReservationUtility.readInt(sc, "Jumlah tamu: ");

            List<Hotel> results = app.searchHotels(location, checkIn, checkOut);
            if (results.isEmpty()) {
                System.out.println("📭 Tidak ada hotel tersedia.");
            } else {
                System.out.println("\n✅ Hotel ditemukan:");
                for (int i = 0; i < results.size(); i++) {
                    System.out.printf("%d. %s%n", i + 1, results.get(i));
                }
            }
        } catch (DateTimeParseException e) {
            System.out.println("⚠️ Format tanggal salah. Gunakan yyyy-MM-dd.");
        }
    }

    private static void bookFlight(TravelApp app, Scanner sc) {
        // Cari dulu
        searchFlights(app, sc);
        System.out.println("\n📌 Untuk memesan, ulangi pencarian atau pilih dari daftar.");
        try {
            String origin = ReservationUtility.readString(sc, "Kota asal: ");
            String dest = ReservationUtility.readString(sc, "Kota tujuan: ");
            String dateStr = ReservationUtility.readString(sc, "Tanggal (yyyy-MM-dd): ");
            LocalDate date = LocalDate.parse(dateStr);
            int idx = ReservationUtility.readInt(sc, "Pilih nomor penerbangan (1,2,...): ") - 1;
            int seats = ReservationUtility.readInt(sc, "Jumlah kursi: ");
            String name = ReservationUtility.readString(sc, "Nama penumpang: ");

            List<Flight> flights = app.searchFlights(origin, dest, date);
            if (idx >= 0 && idx < flights.size()) {
                Flight selected = flights.get(idx);
                FlightReservation res = app.bookFlight(selected, name, seats);
                if (res != null) {
                    System.out.println("✅ Berhasil memesan!");
                    res.display();
                } else {
                    System.out.println("❌ Gagal memesan — kursi tidak tersedia.");
                }
            } else {
                System.out.println("⚠️ Penerbangan tidak ditemukan.");
            }
        } catch (DateTimeParseException e) {
            System.out.println("⚠️ Format tanggal salah.");
        }
    }

    private static void bookHotel(TravelApp app, Scanner sc) {
        searchHotels(app, sc);
        System.out.println("\n📌 Untuk memesan, ulangi pencarian atau pilih dari daftar.");
        try {
            String loc = ReservationUtility.readString(sc, "Kota tujuan: ");
            String inStr = ReservationUtility.readString(sc, "Check-in (yyyy-MM-dd): ");
            String outStr = ReservationUtility.readString(sc, "Check-out (yyyy-MM-dd): ");
            LocalDate in = LocalDate.parse(inStr);
            LocalDate out = LocalDate.parse(outStr);
            int idx = ReservationUtility.readInt(sc, "Pilih nomor hotel (1,2,...): ") - 1;
            int rooms = ReservationUtility.readInt(sc, "Jumlah kamar: ");
            String name = ReservationUtility.readString(sc, "Nama tamu: ");

            List<Hotel> hotels = app.searchHotels(loc, in, out);
            if (idx >= 0 && idx < hotels.size()) {
                Hotel selected = hotels.get(idx);
                HotelReservation res = app.bookHotel(selected, name, rooms, in, out);
                if (res != null) {
                    System.out.println("✅ Berhasil memesan!");
                    res.display();
                } else {
                    System.out.println("❌ Gagal memesan — kamar tidak tersedia.");
                }
            } else {
                System.out.println("⚠️ Hotel tidak ditemukan.");
            }
        } catch (DateTimeParseException e) {
            System.out.println("⚠️ Format tanggal salah.");
        }
    }

    private static void cancelReservation(TravelApp app, Scanner sc) {
        int confNum = ReservationUtility.readInt(sc, "Masukkan nomor konfirmasi: ");
        if (app.cancelReservation(confNum)) {
            System.out.println("✅ Reservasi berhasil dibatalkan.");
        } else {
            System.out.println("❌ Reservasi tidak ditemukan atau sudah dibatalkan.");
        }
    }
}