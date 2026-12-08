import java.util.ArrayList;
import java.util.Scanner;

class Room {
    private int roomNumber;
    private String roomType;
    private double pricePerDay;
    private boolean available;

    public Room(int roomNumber, String roomType, double pricePerDay) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.pricePerDay = pricePerDay;
        this.available = true;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getRoomType() {
        return roomType;
    }

    public double getPricePerDay() {
        return pricePerDay;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}

class Booking {
    private int bookingId;
    private String guestName;
    private int roomNumber;
    private int days;
    private double totalAmount;
    private boolean active;

    public Booking(int bookingId, String guestName, int roomNumber,
                   int days, double totalAmount) {
        this.bookingId = bookingId;
        this.guestName = guestName;
        this.roomNumber = roomNumber;
        this.days = days;
        this.totalAmount = totalAmount;
        this.active = true;
    }

    public int getBookingId() {
        return bookingId;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public boolean isActive() {
        return active;
    }

    public void checkout() {
        active = false;
    }

    public void display() {
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Guest Name: " + guestName);
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Number of Days: " + days);
        System.out.println("Total Amount: Rs. " + totalAmount);
        System.out.println("Status: " + (active ? "Active" : "Checked Out"));
        System.out.println("--------------------------------");
    }
}

public class HotelRoomManagementSystem {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Room> rooms = new ArrayList<>();
    static ArrayList<Booking> bookings = new ArrayList<>();

    static int nextBookingId = 1;

    public static void main(String[] args) {

        addSampleRooms();

        int choice;

        do {
            System.out.println("\n===== HOTEL ROOM MANAGEMENT SYSTEM =====");
            System.out.println("1. View Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. View Bookings");
            System.out.println("4. Checkout");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = readInt();

            switch (choice) {
                case 1:
                    viewRooms();
                    break;

                case 2:
                    bookRoom();
                    break;

                case 3:
                    viewBookings();
                    break;

                case 4:
                    checkout();
                    break;

                case 5:
                    System.out.println("Thank you for using Hotel Room Management System!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 5);

        sc.close();
    }

    static void addSampleRooms() {

        rooms.add(new Room(101, "Single", 1000));
        rooms.add(new Room(102, "Single", 1000));
        rooms.add(new Room(201, "Double", 1800));
        rooms.add(new Room(202, "Double", 1800));
        rooms.add(new Room(301, "Deluxe", 2500));
    }

    static int readInt() {
        while (!sc.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            sc.next();
        }

        int value = sc.nextInt();
        sc.nextLine();

        return value;
    }

    static void viewRooms() {

        System.out.println("\n--- ROOM DETAILS ---");

        for (Room room : rooms) {

            System.out.println(
                "Room " + room.getRoomNumber()
                + " | " + room.getRoomType()
                + " | Rs. " + room.getPricePerDay() + " per day"
                + " | " + (room.isAvailable() ? "Available" : "Booked")
            );
        }
    }

    static void bookRoom() {

        viewRooms();

        System.out.print("\nEnter room number to book: ");
        int roomNumber = readInt();

        Room room = findRoom(roomNumber);

        if (room == null) {
            System.out.println("Room not found.");
            return;
        }

        if (!room.isAvailable()) {
            System.out.println("Sorry, this room is already booked.");
            return;
        }

        System.out.print("Enter guest name: ");
        String guestName = sc.nextLine();

        System.out.print("Enter number of days: ");
        int days = readInt();

        if (days <= 0) {
            System.out.println("Number of days must be greater than zero.");
            return;
        }

        double totalAmount = room.getPricePerDay() * days;

        Booking booking = new Booking(
            nextBookingId,
            guestName,
            roomNumber,
            days,
            totalAmount
        );

        bookings.add(booking);

        room.setAvailable(false);

        System.out.println("\nRoom booked successfully!");
        System.out.println("Booking ID: " + nextBookingId);
        System.out.println("Guest Name: " + guestName);
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Total Amount: Rs. " + totalAmount);

        nextBookingId++;
    }

    static Room findRoom(int roomNumber) {

        for (Room room : rooms) {

            if (room.getRoomNumber() == roomNumber) {
                return room;
            }
        }

        return null;
    }

    static void viewBookings() {

        System.out.println("\n--- BOOKING DETAILS ---");

        if (bookings.isEmpty()) {
            System.out.println("No bookings available.");
            return;
        }

        for (Booking booking : bookings) {
            booking.display();
        }
    }

    static void checkout() {

        System.out.print("Enter booking ID: ");
        int bookingId = readInt();

        for (Booking booking : bookings) {

            if (booking.getBookingId() == bookingId
                    && booking.isActive()) {

                booking.checkout();

                Room room = findRoom(booking.getRoomNumber());

                if (room != null) {
                    room.setAvailable(true);
                }

                System.out.println("Checkout completed successfully.");
                return;
            }
        }

        System.out.println("Active booking not found.");
    }
}
    

