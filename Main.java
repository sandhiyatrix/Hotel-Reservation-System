import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    static ArrayList<Room> rooms = new ArrayList<>();
    static ArrayList<Booking> bookings = new ArrayList<>();
    static int nextBookingId = 1001;
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        addRooms();
        int choice=0;
        do {
            System.out.println("\n==================================");
            System.out.println("      HOTEL RESERVATION SYSTEM");
            System.out.println("==================================");
            System.out.println("1. View All Rooms");
            System.out.println("2. Search Available Rooms");
            System.out.println("3. Book a Room");
            System.out.println("4. View Booking Details");
            System.out.println("5. Cancel Booking");
            System.out.println("6. Exit");
            System.out.println("==================================");
            System.out.print("Enter your choice: ");
            if (!sc.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                sc.nextLine();
                continue;
            }
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    viewRooms();
                    break;
                case 2:
                    searchAvailableRooms();
                    break;
                case 3:
                    bookRoom();
                    break;
                case 4:
                    viewBooking();
                    break;
                case 5:
                    cancelBooking();
                    break;
                case 6:
                    System.out.println("Thank you for visiting!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 6);
        sc.close();
    }
    static void addRooms() {
        rooms.add(new Room(101, "Standard", 1500));
        rooms.add(new Room(102, "Standard", 1500));
        rooms.add(new Room(201, "Deluxe", 2500));
        rooms.add(new Room(202, "Deluxe", 2500));
        rooms.add(new Room(301, "Suite", 4000));
    }
    static void viewRooms() {
        System.out.println("\n========== ROOM DETAILS ==========");
        System.out.printf("%-12s %-12s %-15s %-10s%n","Room No", "Type", "Price/Day", "Status");
        for (Room room : rooms) {
            room.displayRoom();
        }
    }
    static void searchAvailableRooms() {
        boolean found = false;
        System.out.println("\nAvailable Rooms:");
        for (Room room : rooms) {

            if (room.isAvailable()) {
                room.displayRoom();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No rooms available.");
        }
    }
    static void bookRoom() {
        searchAvailableRooms();
        System.out.print("\nEnter Customer Name: ");
        String name = sc.nextLine().trim();
        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine().trim();
        if (name.isEmpty() || !phone.matches("\\d{10}")) {
            System.out.println("Invalid customer details.");
            return;
        }
        System.out.print("Enter Room Number: ");
        if (!sc.hasNextInt()) {
            System.out.println("Invalid room number.");
            sc.nextLine();
            return;
        }
        int roomNumber = sc.nextInt();
        System.out.print("Enter Number of Days: ");
        if (!sc.hasNextInt()) {
            System.out.println("Invalid number of days.");
            sc.nextLine();
            return;
        }
        int days = sc.nextInt();
        sc.nextLine();
        if (days <= 0) {
            System.out.println("Days must be greater than zero.");
            return;
        }
        Room selectedRoom = null;
        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNumber) {
                selectedRoom = room;
                break;
            }
        }
        if (selectedRoom == null) {
            System.out.println("Room not found.");
            return;
        }
        if (!selectedRoom.isAvailable()) {
            System.out.println("Sorry! Room is already booked.");
            return;
        }

        double amount = selectedRoom.getPrice() * days;

        System.out.printf("Total Amount: Rs. %.2f%n", amount);

        System.out.print("Confirm Payment? (yes/no): ");
        String payment = sc.nextLine().trim();

        if (!payment.equalsIgnoreCase("yes")) {
            System.out.println("Booking cancelled. Payment not completed.");
            return;
        }
        Booking booking = new Booking(
                nextBookingId,
                name,
                phone,
                selectedRoom,
                days
        );
        bookings.add(booking);
        selectedRoom.setAvailable(false);
        System.out.println("\nPayment Successful!");
        System.out.println("Room Booked Successfully!");
        booking.displayBooking();
        nextBookingId++;
    }
    static void viewBooking() {
        System.out.print("Enter Booking ID: ");
        if (!sc.hasNextInt()) {
            System.out.println("Invalid booking ID.");
            sc.nextLine();
            return;
        }
        int id = sc.nextInt();
        sc.nextLine();
        for (Booking booking : bookings) {
            if (booking.getBookingId() == id) {
                booking.displayBooking();
                return;
            }
        }
        System.out.println("Booking not found.");
    }
    static void cancelBooking() {
        System.out.print("Enter Booking ID to Cancel: ");
        if (!sc.hasNextInt()) {
            System.out.println("Invalid booking ID.");
            sc.nextLine();
            return;
        }
        int id = sc.nextInt();
        sc.nextLine();
        for (Booking booking : bookings) {

            if (booking.getBookingId() == id) {

                booking.getRoom().setAvailable(true);
                bookings.remove(booking);

                System.out.println("Booking Cancelled Successfully!");
                return;
            }
        }
        System.out.println("Booking not found.");
    }
}

