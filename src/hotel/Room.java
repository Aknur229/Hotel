package hotel;

public class Room {
    private int roomNumber;
    private String roomType;
    private double pricePerNight;
    private boolean available;
    private static int totalRooms = 0;

    public Room() {
        this(0, "Standard", 0, true);
    }

    public Room(int roomNumber, String roomType, double pricePerNight, boolean available) {
        setRoomNumber(roomNumber);
        this.roomType = roomType;
        setPricePerNight(pricePerNight);
        this.available = available;
        totalRooms++;
    }

    public int getRoomNumber() { return roomNumber; }
    public void setRoomNumber(int roomNumber) {
        if (roomNumber >= 0) this.roomNumber = roomNumber;
        else System.out.println("Invalid room number!");
    }

    public String getRoomType() { return roomType; }
    public void setRoomType(String roomType) { this.roomType = roomType; }

    public double getPricePerNight() { return pricePerNight; }
    public void setPricePerNight(double pricePerNight) {
        if (pricePerNight >= 0) this.pricePerNight = pricePerNight;
        else System.out.println("Invalid price!");
    }

    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    public String getRoomInfo() {
        return "Room: " + roomNumber + ", Type: " + roomType
                + ", Price per night: " + pricePerNight
                + ", Available: " + available;
    }

    public void bookRoom() {
        if (available) {
            this.available = false;
        } else {
            System.out.println("Room is not available!");
        }
    }

    public static int getTotalRooms() {
        return totalRooms;
    }
}