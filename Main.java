import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner INPUT = new Scanner(System.in);
    private static final List<Room> ROOMS = new ArrayList<>();

    public static void main(String[] args) {
        for (int number = 101; number <= 110; number++) ROOMS.add(new Room(number));
        System.out.println("=== Simple Hotel Management System ===");
        while (true) {
            System.out.println("\n1. View rooms  2. Check in  3. Check out  4. Exit");
            int choice = readInt("Choose an option: ");
            switch (choice) {
                case 1: showRooms(); break;
                case 2: checkIn(); break;
                case 3: checkOut(); break;
                case 4: System.out.println("Goodbye!"); return;
                default: System.out.println("Please choose 1, 2, 3, or 4.");
            }
        }
    }

    private static void showRooms() {
        System.out.println("\nRoom    Status       Guest");
        for (Room room : ROOMS)
            System.out.printf("%-7d %-12s %s%n", room.number, room.guest == null ? "Available" : "Occupied", room.guest == null ? "-" : room.guest);
    }

    private static void checkIn() {
        int number = readInt("Room number: ");
        Room room = findRoom(number);
        if (room == null) { System.out.println("Room not found."); return; }
        if (room.guest != null) { System.out.println("That room is already occupied."); return; }
        System.out.print("Guest name: ");
        String name = INPUT.nextLine().trim();
        if (name.isEmpty()) { System.out.println("Guest name cannot be empty."); return; }
        room.guest = name;
        System.out.println(name + " checked into room " + number + ".");
    }

    private static void checkOut() {
        int number = readInt("Room number: ");
        Room room = findRoom(number);
        if (room == null) { System.out.println("Room not found."); return; }
        if (room.guest == null) { System.out.println("That room is already available."); return; }
        System.out.println(room.guest + " checked out of room " + number + ".");
        room.guest = null;
    }

    private static Room findRoom(int number) {
        for (Room room : ROOMS) if (room.number == number) return room;
        return null;
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Integer.parseInt(INPUT.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Enter a valid number."); }
        }
    }

    private static class Room {
        final int number;
        String guest;
        Room(int number) { this.number = number; }
    }
}
