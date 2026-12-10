import java.util.*;

public class LibraryTest {
    private static void assertEquals(double expected, double actual, String label) {
        if (Math.abs(expected - actual) > 1e-4) {
            throw new AssertionError(label + ": expected " + expected + " but got " + actual);
        }
    }

    private static void assertEquals(int expected, int actual, String label) {
        if (expected != actual) {
            throw new AssertionError(label + ": expected " + expected + " but got " + actual);
        }
    }

    private static void assertTrue(boolean cond, String label) {
        if (!cond) {
            throw new AssertionError(label + ": expected true");
        }
    }

    public static void main(String[] args) {
        testBorrowLimitsAndPeriods();
        testReturnFinesAndOnTime();
        testUnavailableAndMissingLoan();
        testEstimateFine();
        System.out.println("LibraryTest: all characterization tests passed.");
    }

    private static void testBorrowLimitsAndPeriods() {
        Library lib = new Library();
        for (int i = 1; i <= 6; i++) {
            lib.books.add(new Book("B" + i, "ISBN" + i, "Auth", 2020, 1));
        }
        Member student = new Member("Ana", "student", "ana@mail.com");
        Member staff = new Member("Budi", "staff", "budi@mail.com");
        Member guest = new Member("Citra", "guest", "citra@mail.com");
        lib.members.add(student);
        lib.members.add(staff);
        lib.members.add(guest);

        // Student limit = 5, period = 14
        for (int i = 1; i <= 6; i++) {
            lib.borrow("Ana", "ISBN" + i);
        }
        assertEquals(5, student.borrowed.size(), "student borrow limit");
        assertEquals(14, lib.loans.get(0).dueDay, "student loan period");

        // Guest limit = 2, period = 7
        lib.books.add(new Book("G1", "G1", "A", 2020, 3));
        lib.books.add(new Book("G2", "G2", "A", 2020, 3));
        lib.books.add(new Book("G3", "G3", "A", 2020, 3));
        lib.borrow("Citra", "G1");
        lib.borrow("Citra", "G2");
        lib.borrow("Citra", "G3");
        assertEquals(2, guest.borrowed.size(), "other member borrow limit");
        assertEquals(7, lib.loans.get(5).dueDay, "other member loan period");

        // Staff period = 30
        lib.borrow("Budi", "G3");
        assertEquals(1, staff.borrowed.size(), "staff borrowed 1");
        assertEquals(30, lib.loans.get(7).dueDay, "staff loan period");
    }

    private static void testReturnFinesAndOnTime() {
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

        lib.borrow("Ana", "111");   // due 14
        lib.borrow("Budi", "222");  // due 30
        lib.borrow("Citra", "333"); // due 7

        // On day 20: Ana is 6 days late (6000), Budi is early (0), Citra is 13 days late (26000)
        lib.today = 20;
        assertEquals(6000.0, lib.returnBook("Ana", "111"), "student late fine");
        assertEquals(0.0, lib.returnBook("Budi", "222"), "staff early return fine");
        assertEquals(26000.0, lib.returnBook("Citra", "333"), "guest late fine");

        assertEquals(6000, student.finesPaid, "student finesPaid");
        assertEquals(0, staff.finesPaid, "staff finesPaid");
        assertEquals(26000, guest.finesPaid, "guest finesPaid");
        assertEquals(2, lib.findBook("111").available, "book availability restored");
        assertEquals(0, student.borrowed.size(), "borrowed list cleared");
        assertTrue(lib.loans.get(0).returned, "loan marked returned");
    }

    private static void testUnavailableAndMissingLoan() {
        Library lib = new Library();
        lib.books.add(new Book("Solo", "S1", "Author", 2021, 1));
        Member m1 = new Member("M1", "student", "m1@mail.com");
        Member m2 = new Member("M2", "student", "m2@mail.com");
        lib.members.add(m1);
        lib.members.add(m2);

        lib.borrow("M1", "S1");
        lib.borrow("M2", "S1"); // out of stock
        lib.borrow("M2", "UNKNOWN"); // missing isbn
        assertEquals(0, m2.borrowed.size(), "cannot borrow unavailable book");
        assertEquals(0.0, lib.returnBook("M2", "S1"), "returnBook with no loan returns 0");
    }

    private static void testEstimateFine() {
        Library lib = new Library();
        assertEquals(5000.0, lib.estimateFine("student", 5), "estimate student fine");
        assertEquals(2500.0, lib.estimateFine("staff", 5), "estimate staff fine");
        assertEquals(10000.0, lib.estimateFine("guest", 5), "estimate other fine");
    }
}
