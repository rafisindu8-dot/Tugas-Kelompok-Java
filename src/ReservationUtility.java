import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public final class ReservationUtility {
    private static final Random RAND = new Random();

    // Private constructor → tidak bisa diinstansiasi
    private ReservationUtility() {}

    public static boolean isValidName(String name) {
        return name != null && name.trim().matches("[A-Za-z\\s]+");
    }

    public static int generateConfirmationNumber() {
        return 100000 + RAND.nextInt(900000); // 6-digit
    }

    // Validasi input dengan penanganan eksepsi
    public static String readString(Scanner sc, String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = sc.nextLine().trim();
                if (!input.isEmpty()) return input;
                System.out.println("⚠️ Input tidak boleh kosong.");
            } catch (Exception e) {
                System.out.println("⚠️ Input tidak valid. Coba lagi.");
                sc.nextLine(); // bersihkan buffer
            }
        }
    }

    public static int readInt(Scanner sc, String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("⚠️ Harus berupa angka. Coba lagi.");
                sc.nextLine();
            }
        }
    }
}