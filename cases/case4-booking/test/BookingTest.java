public class BookingTest {
    private static void assertEquals(double expected, double actual, String label) {
        if (Math.abs(expected - actual) > 1e-4) {
            throw new AssertionError(label + ": expected " + expected + " but got " + actual);
        }
    }

    private static void assertTrue(boolean cond, String label) {
        if (!cond) {
            throw new AssertionError(label + ": expected true");
        }
    }

    public static void main(String[] args) {
        testValidationFailures();
        testPricingByRoomTypeAndFloor();
        testOverlapAndCancel();
        System.out.println("BookingTest: all characterization tests passed.");
    }

    private static void testValidationFailures() {
        Booking b = new Booking();
        b.addRoom(new Room("R1", "standard", 5, 1));

        assertEquals(-1.0, b.book("MISSING", "Mon", 9, 10, "Ana", 2), "unknown room");
        assertEquals(-1.0, b.book("R1", "Mon", 7, 9, "Ana", 2), "before opening hour 8");
        assertEquals(-1.0, b.book("R1", "Mon", 18, 21, "Ana", 2), "after closing hour 20");
        assertEquals(-1.0, b.book("R1", "Mon", 12, 12, "Ana", 2), "end <= start");
        assertEquals(-1.0, b.book("R1", "Mon", 9, 10, "Ana", 6), "over capacity");
    }

    private static void testPricingByRoomTypeAndFloor() {
        Booking b = new Booking();
        b.addRoom(new Room("Std1", "standard", 4, 2));
        b.addRoom(new Room("Meet1", "meeting", 10, 2));
        b.addRoom(new Room("Hall7", "hall", 200, 7));
        b.addRoom(new Room("Std5", "standard", 4, 5));

        assertEquals(100000.0, b.book("Std1", "Mon", 8, 10, "A", 2), "standard floor < 5");
        assertEquals(240000.0, b.book("Meet1", "Mon", 9, 11, "B", 6), "meeting floor < 5");
        assertEquals(1440000.0, b.book("Hall7", "Mon", 13, 17, "C", 150), "hall floor >= 5 (+20%)");
        assertEquals(120000.0, b.book("Std5", "Tue", 8, 10, "D", 2), "standard floor 5 (+20%)");
    }

    private static void testOverlapAndCancel() {
        Booking b = new Booking();
        b.addRoom(new Room("R1", "meeting", 10, 2));

        assertTrue(b.isFree("R1", "Mon", 9, 11), "initially free");
        assertEquals(240000.0, b.book("R1", "Mon", 9, 11, "Ana", 6), "first booking succeeds");
        assertTrue(!b.isFree("R1", "Mon", 10, 12), "overlapping slot not free");
        assertTrue(b.isFree("R1", "Mon", 11, 13), "adjacent slot is free");
        assertTrue(b.isFree("R1", "Tue", 9, 11), "different day is free");
        assertEquals(-1.0, b.book("R1", "Mon", 10, 12, "Budi", 4), "overlapping booking rejected");

        b.cancel("R1", "Mon", 9);
        assertTrue(b.isFree("R1", "Mon", 10, 12), "slot free after cancel");
        assertEquals(240000.0, b.book("R1", "Mon", 10, 12, "Budi", 4), "rebooking after cancel succeeds");

        b.cancel("R1", "Mon", 15); // non-existent cancel does not affect existing booking
        assertTrue(!b.isFree("R1", "Mon", 10, 12), "existing booking still active");
    }
}
