package hotel;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("HOTEL MANAGEMENT SYSTEM");

        Guest guest1 = new Guest();

        System.out.print("Enter guest name: ");
        String name = scanner.nextLine();
        System.out.print("Enter guest age: ");
        int age = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter guest email: ");
        String email = scanner.nextLine();

        Guest guest2 = new Guest(name, age, email, false);

        System.out.println("\nGuest information:");
        System.out.println(guest2.getGuestInfo());

        guest2.setAge(guest2.getAge() + 1);
        guest2.setEmail("updated_" + guest2.getEmail());
        System.out.println("\nGuest after modification:");
        System.out.println(guest2.getGuestInfo());

        guest2.checkIn();
        System.out.println("After check-in:");
        System.out.println(guest2.getGuestInfo());

        Guest guest3 = new Guest("Anna", 22, "anna@gmail.com", false);
        Guest guest4 = new Guest("David", 30, "david@gmail.com", false);
        Guest[] guests = {guest2, guest3, guest4};

        System.out.println("\n=== HOTEL GUESTS ===");
        for (int i = 0; i < guests.length; i++) {
            System.out.println(guests[i].getGuestInfo());
        }

        Room room1 = new Room();
        Room room2 = new Room(101, "Deluxe", 15000, true);
        Room room3 = new Room(102, "Standard", 10000, true);
        Room room4 = new Room(103, "Suite", 20000, false);
        Room[] rooms = {room2, room3, room4};

        System.out.println("\n=== HOTEL ROOMS ===");
        for (int i = 0; i < rooms.length; i++) {
            System.out.println(rooms[i].getRoomInfo());
        }

        System.out.println("\nRoom before modification:");
        System.out.println(room2.getRoomInfo());
        room2.setRoomType("Luxury");
        room2.setPricePerNight(16000);
        System.out.println("Room after modification:");
        System.out.println(room2.getRoomInfo());

        room2.bookRoom();
        System.out.println("After booking:");
        System.out.println(room2.getRoomInfo());
        System.out.println("Total rooms: " + Room.getTotalRooms());

        Booking booking1 = new Booking();
        Booking booking2 = new Booking(101, guest2.getName(),
                room2.getRoomNumber(), 3, room2.getPricePerNight(), false);
        Booking booking3 = new Booking(102, guest3.getName(),
                room3.getRoomNumber(), 2, room3.getPricePerNight(), false);

        Booking[] bookings = {booking1, booking2, booking3};

        System.out.println("\n=== HOTEL BOOKINGS ===");
        for (int i = 0; i < bookings.length; i++) {
            System.out.println("\nBooking ID: " + bookings[i].getBookingId());
            System.out.println("Guest: " + bookings[i].getGuestName());
            System.out.println("Room number: " + bookings[i].getRoomNumber());
            System.out.println("Nights: " + bookings[i].getNights());
            System.out.println("Active: " + bookings[i].isActive());
        }

        booking2.activateBooking();
        System.out.println("\nBooking 101 after activation:");
        System.out.println("Active: " + booking2.isActive());
        System.out.println("Total price: " + booking2.calculateTotal());

        booking2.setNights(2);
        System.out.println("Updated nights: " + booking2.getNights());
        System.out.println("Updated total price: " + booking2.calculateTotal());

        booking2.cancelBooking();
        System.out.println("After cancellation: " + booking2.isActive());
        System.out.println("Total bookings: " + Booking.getTotalBookings());

        scanner.close();
    }
}