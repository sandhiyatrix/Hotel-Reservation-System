
public class Booking {
    private final int bookingId;
    private final String customerName;
    private final String phoneNumber;
    private final Room room;
    private final int days;
    private final double totalAmount;
    public Booking(int bookingId, String customerName,String phoneNumber, Room room, int days) 
    {
        this.bookingId = bookingId;
        this.customerName = customerName;
        this.phoneNumber = phoneNumber;
        this.room = room;
        this.days = days;
        this.totalAmount = room.getPrice() * days;
    }
    public int getBookingId() {
        return bookingId;
    }
    public Room getRoom() {
        return room;
    }
    public void displayBooking() {
        System.out.println("\n========== BOOKING DETAILS ==========");
        System.out.println("Booking ID    : " + bookingId);
        System.out.println("Customer Name : " + customerName);
        System.out.println("Phone Number  : " + phoneNumber);
        System.out.println("Room Number   : " + room.getRoomNumber());
        System.out.println("Room Type     : " + room.getRoomType());
        System.out.println("Days          : " + days);
        System.out.printf("Total Amount  : Rs. %.2f%n", totalAmount);
        System.out.println("=====================================");
    }
}

