// Library - legacy loan + fine system.  javac Library.java && java Library
import java.util.*;

class Book {
    String title; String isbn; String author; int year; int copies; int available;
    Book(String title, String isbn, String author, int year, int copies){
        this.title=title; this.isbn=isbn; this.author=author; this.year=year; this.copies=copies; this.available=copies;
    }
}
class Member {
    String name; String type; String email; int finesPaid;
    List<String> borrowed = new ArrayList<>();
    Member(String name, String type, String email){ this.name=name; this.type=type; this.email=email; }
}
class Loan {
    String isbn; String member; int dueDay; boolean returned;
    Loan(String isbn, String member, int dueDay){ this.isbn=isbn; this.member=member; this.dueDay=dueDay; }
}
public class Library {
    List<Book> books = new ArrayList<>();
    List<Member> members = new ArrayList<>();
    List<Loan> loans = new ArrayList<>();
    int today = 0;
    private final LoanPolicy loanPolicy = new LoanPolicy();
    private final FinePolicy finePolicy = new FinePolicy();

    Book findBook(String isbn){ for (Book b : books) if (b.isbn.equals(isbn)) return b; return null; }
    Member findMember(String name){ for (Member m : members) if (m.name.equals(name)) return m; return null; }

    void borrow(String memberName, String isbn) {
        Member m = findMember(memberName);
        int limit = loanPolicy.borrowLimit(m.type);
        int period = loanPolicy.loanPeriodDays(m.type);
        if (m.borrowed.size() >= limit) { System.out.println(m.name + " hit limit " + limit); return; }
        Book b = findBook(isbn);
        if (b == null || b.available <= 0) { System.out.println("Unavailable: " + isbn); return; }
        b.available--; m.borrowed.add(isbn);
        loans.add(new Loan(isbn, m.name, today + period));
        System.out.println(m.name + " borrowed " + b.title + ", due day " + (today + period));
    }
    double returnBook(String memberName, String isbn) {
        Member m = findMember(memberName);
        Loan loan = null;
        for (Loan l : loans) if (l.isbn.equals(isbn) && l.member.equals(memberName) && !l.returned) loan = l;
        if (loan == null) { System.out.println("No loan"); return 0; }
        loan.returned = true;
        Book b = findBook(isbn); b.available++; m.borrowed.remove(isbn);
        int daysLate = Math.max(0, today - loan.dueDay);
        double fine = finePolicy.calculateFine(m.type, daysLate);
        m.finesPaid += (int) fine;
        System.out.println(m.name + " returned " + b.title + ", " + daysLate + " late, fine " + fine);
        return fine;
    }
    double estimateFine(String memberType, int daysLate) {
        return finePolicy.calculateFine(memberType, daysLate);
    }
    void report() {
        System.out.println("-- report day " + today + " --");
        for (Member m : members) System.out.println(m.name + " holds " + m.borrowed.size() + ", fines " + m.finesPaid);
    }
    public static void main(String[] a) {
        Library lib = new Library();
        lib.books.add(new Book("Refactoring", "111", "Fowler", 2018, 2));
        lib.books.add(new Book("Clean Code", "222", "Martin", 2008, 1));
        lib.members.add(new Member("Ana", "student", "ana@mail.com"));
        lib.borrow("Ana", "111");
        lib.borrow("Ana", "222");
        lib.today = 20;
        lib.returnBook("Ana", "111");
        lib.report();
        System.out.println("Estimate staff 5 late: " + lib.estimateFine("staff", 5));
    }
}
