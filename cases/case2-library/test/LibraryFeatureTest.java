public class LibraryFeatureTest {
    private static void assertEquals(double expected, double actual, String label) {
        if (Math.abs(expected - actual) > 1e-4) {
            throw new AssertionError(label + ": expected " + expected + " but got " + actual);
        }
    }

    public static void main(String[] args) {
        testFineCapOnEstimateAndReturn();
        System.out.println("LibraryFeatureTest: all feature tests passed.");
    }

    private static void testFineCapOnEstimateAndReturn() {
        Library lib = new Library();
        lib.books.add(new Book("Refactoring", "111", "Fowler", 2018, 2));
        lib.books.add(new Book("Clean Code", "222", "Martin", 2008, 2));
        lib.books.add(new Book("Patterns", "333", "GoF", 1994, 2));

        Member student = new Member("Ana", "student", "ana@mail.com");
        Member staff = new Member("Budi", "staff", "budi@mail.com");
        Member guest = new Member("Citra", "guest", "citra@mail.com");
        lib.members.add(student);
        lib.members.add(staff);
        lib.members.add(guest);

        // Caps: student=15_000, staff=10_000, guest=30_000
        assertEquals(15_000.0, lib.estimateFine("student", 30), "student fine capped at 15000");
        assertEquals(10_000.0, lib.estimateFine("staff", 30), "staff fine capped at 10000");
        assertEquals(30_000.0, lib.estimateFine("guest", 30), "guest fine capped at 30000");

        lib.borrow("Ana", "111");   // due 14
        lib.borrow("Budi", "222");  // due 30
        lib.borrow("Citra", "333"); // due 7
        lib.today = 60;             // 46, 30, 53 days late -> all hit cap

        assertEquals(15_000.0, lib.returnBook("Ana", "111"), "student returnBook fine capped");
        assertEquals(10_000.0, lib.returnBook("Budi", "222"), "staff returnBook fine capped");
        assertEquals(30_000.0, lib.returnBook("Citra", "333"), "guest returnBook fine capped");
        assertEquals(15_000, student.finesPaid, "student finesPaid reflects capped amount");
    }
}
