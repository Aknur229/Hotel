package hotel;

public class Booking {
    private int bookingId;
    private String guestName;
    private int roomNumber;
    private int nights;
    private double pricePerNight;
    private boolean active;
    private static int totalBookings = 0;

    public Booking() {
        this(0, "Unknown", 0, 1, 0, false);
    }

    public Booking(int bookingId, String guestName, int roomNumber,
                   int nights, double pricePerNight, boolean active) {
        this.bookingId = bookingId;
        this.guestName = guestName;
        this.roomNumber = roomNumber;
        setNights(nights);
        setPricePerNight(pricePerNight);
        this.active = active;
        totalBookings++;
    }

    public int getBookingId() { return bookingId; }
    public void setBookingId(int bookingId) { this.bookingId = bookingId; }

    public String getGuestName() { return guestName; }
    public void setGuestName(String guestName) { this.guestName = guestName; }

    public int getRoomNumber() { return roomNumber; }
    public void setRoomNumber(int roomNumber) { this.roomNumber = roomNumber; }

    public int getNights() { return nights; }
    public void setNights(int nights) {
        if (nights > 0) this.nights = nights;
        else System.out.println("Nights must be positive!");
    }

    public double getPricePerNight() { return pricePerNight; }
    public void setPricePerNight(double pricePerNight) {
        if (pricePerNight >= 0) this.pricePerNight = pricePerNight;
        else System.out.println("Invalid price!");
    }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    public double calculateTotal() {
        return nights * pricePerNight;
    }

    public void activateBooking() {
        this.active = true;
    }

    public void cancelBooking() {
        this.active = false;
    }

    public static int getTotalBookings() {
        return totalBookings;
    }
}
