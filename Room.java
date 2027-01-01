
public class Room {
    private final int roomNumber;
    private final String roomType;
    private final double price;
    private boolean available;
    public Room(int roomNumber, String roomType, double price) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.price = price;
        this.available = true;
    }
    public int getRoomNumber() {
        return roomNumber;
    }
    public String getRoomType() {
        return roomType;
    }
    public double getPrice() {
        return price;
    }
    public boolean isAvailable() {
        return available;
    }
    public void setAvailable(boolean available) {
        this.available = available;
    }
    public void displayRoom() {
        System.out.printf("%-12d %-12s Rs. %-10.2f %-10s%n",
                roomNumber,
                roomType,
                price,
                available ? "Available" : "Booked");
    }
}
