// Booking - legacy reservation system.  javac Booking.java && java Booking
import java.util.*;

class Room {
    String name; String type; int capacity; int floor;
    Room(String name, String type, int capacity, int floor){ this.name=name; this.type=type; this.capacity=capacity; this.floor=floor; }
}
class Reservation {
    String room; String day; int start; int end; String by; int people; boolean cancelled;
    Reservation(String room, String day, int start, int end, String by, int people){
        this.room=room; this.day=day; this.start=start; this.end=end; this.by=by; this.people=people;
    }
}
public class Booking {
    private static final int OPEN_HOUR = 8;
    private static final int CLOSE_HOUR = 20;
    private static final int HIGH_FLOOR_THRESHOLD = 5;
    private static final double HIGH_FLOOR_MULTIPLIER = 1.2;

    List<Room> rooms = new ArrayList<>();
    List<Reservation> reservations = new ArrayList<>();
    void addRoom(Room r){ rooms.add(r); }
    Room findRoom(String name){ for (Room r : rooms) if (r.name.equals(name)) return r; return null; }

    boolean isFree(String roomName, String day, int start, int end) {
        for (Reservation r : reservations)
            if (!r.cancelled && r.room.equals(roomName) && r.day.equals(day) && start < r.end && end > r.start) return false;
        return true;
    }

    private Room validateBooking(String roomName, String day, int start, int end, int people) {
        Room room = findRoom(roomName);
        if (room == null) { System.out.println("No room: " + roomName); return null; }
        if (start < OPEN_HOUR || end > CLOSE_HOUR || end <= start) { System.out.println("Bad time"); return null; }
        if (people > room.capacity) { System.out.println("Over capacity " + room.capacity); return null; }
        if (!isFree(roomName, day, start, end)) { System.out.println("Clash on " + roomName + " " + day); return null; }
        return room;
    }

    double book(String roomName, String day, int start, int end, String by, int people) {
        Room room = validateBooking(roomName, day, start, end, people);
        if (room == null) return -1;
        int hours = end - start;
        double price;
        if (room.type.equals("standard")) price = hours * 50000;
        else if (room.type.equals("meeting")) price = hours * 120000;
        else price = hours * 300000;
        if (room.floor >= HIGH_FLOOR_THRESHOLD) price = price * HIGH_FLOOR_MULTIPLIER;
        reservations.add(new Reservation(roomName, day, start, end, by, people));
        System.out.println(by + " booked " + roomName + " " + day + " " + start + "-" + end + " (" + people + "p) = " + price);
        return price;
    }
    void cancel(String roomName, String day, int start) {
        for (Reservation r : reservations)
            if (!r.cancelled && r.room.equals(roomName) && r.day.equals(day) && r.start == start) { r.cancelled = true; System.out.println("Cancelled " + roomName + " " + day); return; }
        System.out.println("Nothing to cancel");
    }
    public static void main(String[] a) {
        Booking b = new Booking();
        b.addRoom(new Room("R1", "meeting", 10, 2));
        b.addRoom(new Room("Sky", "hall", 200, 7));
        b.book("R1", "Mon", 9, 11, "Ana", 6);
        b.book("R1", "Mon", 10, 12, "Budi", 4);
        b.book("Sky", "Mon", 13, 17, "Citra", 150);
        b.cancel("R1", "Mon", 9);
        b.book("R1", "Mon", 10, 12, "Budi", 4);
    }
}
