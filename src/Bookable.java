public interface Bookable {
    boolean book();
    void cancel();
    int getConfirmationNumber();
}