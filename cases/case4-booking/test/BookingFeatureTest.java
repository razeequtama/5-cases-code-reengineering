public class BookingFeatureTest {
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
        testCleanupBufferBlocksAdjacentSlot();
        testCancelledBookingDoesNotRequireCleanupBuffer();
        System.out.println("BookingFeatureTest: all feature tests passed.");
    }

    private static void testCleanupBufferBlocksAdjacentSlot() {
        Booking b = new Booking(1); // 1-hour cleanup buffer
        b.addRoom(new Room("R1", "meeting", 10, 2));

        assertEquals(240_000.0, b.book("R1", "Mon", 10, 12, "Ana", 4), "initial booking succeeds");
        assertTrue(!b.isFree("R1", "Mon", 12, 14), "adjacent slot after end blocked by 1h cleanup buffer");
        assertTrue(!b.isFree("R1", "Mon", 8, 10), "adjacent slot before start blocked by 1h cleanup buffer");
        assertEquals(-1.0, b.book("R1", "Mon", 12, 14, "Budi", 4), "booking inside cleanup buffer rejected");
        assertEquals(240_000.0, b.book("R1", "Mon", 13, 15, "Budi", 4), "booking after 1h cleanup buffer succeeds");
    }

    private static void testCancelledBookingDoesNotRequireCleanupBuffer() {
        Booking b = new Booking(1);
        b.addRoom(new Room("R1", "meeting", 10, 2));
        b.book("R1", "Mon", 10, 12, "Ana", 4);
        b.cancel("R1", "Mon", 10);

        assertTrue(b.isFree("R1", "Mon", 12, 14), "cancelled booking leaves adjacent slot free");
        assertEquals(240_000.0, b.book("R1", "Mon", 12, 14, "Budi", 4), "can book right after cancelled slot");
    }
}
