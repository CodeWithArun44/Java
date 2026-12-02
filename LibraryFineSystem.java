import java.util.ArrayList;
import java.util.List;

class Book {
    private final String isbn;
    private final String title;
    private final String author;

    // 1. Overloaded Constructor: (title) -> chains to 2-arg constructor
    public Book(String title) {
        this(title, "Unknown Author");
    }

    // 2. Overloaded Constructor: (title, author) -> chains to 3-arg master constructor
    public Book(String title, String author) {
        this(title, author, "ISBN-UNASSIGNED");
    }

    // 3. Master Constructor: (title, author, isbn)
    public Book(String title, String author, String isbn) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Book title cannot be blank.");
        }
        this.title = title;
        this.author = (author != null && !author.isBlank()) ? author : "Unknown Author";
        this.isbn = (isbn != null && !isbn.isBlank()) ? isbn : "ISBN-UNASSIGNED";
    }

    public String getTitle() {
        return title;
    }

    @Override
    public String toString() {
        return String.format("\"%s\" by %s [%s]", title, author, isbn);
    }
}

class Member {
    private final String memberId;
    private final String name;
    private final boolean isPremium;
    private final List<String> borrowedRecords;

    // Rate constants in exact integer cents (avoids floating-point inaccuracy)
    private static final int DAILY_FINE_CENTS = 50; // $0.50 per overdue day

    public Member(String memberId, String name, boolean isPremium) {
        this.memberId = memberId;
        this.name = name;
        this.isPremium = isPremium;
        this.borrowedRecords = new ArrayList<>();
    }

    // =========================================================================
    // Overloaded borrow(...) methods
    // =========================================================================

    // 1. Single book with default 14-day loan period
    public void borrow(Book book) {
        System.out.print("[Overload: borrow(Book)] -> ");
        borrow(book, 14); // Chains to borrow(Book, int)
    }

    // 2. Single book with custom loan duration in days
    public void borrow(Book book, int days) {
        System.out.println("[Overload: borrow(Book, int)] -> " + name + " borrowed " + book + " for " + days + " days.");
        borrowedRecords.add(book.getTitle() + " (" + days + " days)");
    }

    // 3. Multiple books via varargs (each gets default 14-day loan period)
    public void borrow(Book... books) {
        System.out.println("[Overload: borrow(Book... varargs)] -> " + name + " batch-borrowing " + books.length + " book(s):");
        for (Book b : books) {
            borrowedRecords.add(b.getTitle() + " (14 days)");
            System.out.println("    - " + b);
        }
    }

    // =========================================================================
    // Overloaded calculateFine(...) methods (Pure Integer Arithmetic)
    // =========================================================================

    // Helper: Converts exact integer cents into "$X.YY" readable format
    private String formatCents(long totalCents) {
        long dollars = totalCents / 100L;
        long cents = totalCents % 100L;
        return String.format("$%d.%02d", dollars, cents);
    }

    // 1. calculateFine(int days)
    public String calculateFine(int overdueDays) {
        System.out.print("[Overload: calculateFine(int)] -> ");
        if (overdueDays <= 0) {
            return formatCents(0L);
        }
        long fineCents = (long) overdueDays * DAILY_FINE_CENTS;
        return formatCents(fineCents);
    }

    // 2. calculateFine(long milliseconds) -> converts overdue ms to ceiling days in integer math
    public String calculateFine(long overdueMillis) {
        System.out.print("[Overload: calculateFine(long)] -> ");
        if (overdueMillis <= 0L) {
            return formatCents(0L);
        }
        long millisPerDay = 24L * 60L * 60L * 1000L; // 86,400,000 ms
        // Integer ceiling division: any fraction of an overdue day counts as 1 full day
        long overdueDays = (overdueMillis + millisPerDay - 1L) / millisPerDay;
        long fineCents = overdueDays * DAILY_FINE_CENTS;
        return formatCents(fineCents) + " (" + overdueDays + " overdue day(s))";
    }

    // 3. calculateFine(int days, boolean isPremiumMember) -> 50% discount for premium members
    public String calculateFine(int overdueDays, boolean isPremiumMember) {
        System.out.print("[Overload: calculateFine(int, boolean)] -> ");
        if (overdueDays <= 0) {
            return formatCents(0L);
        }
        long baseCents = (long) overdueDays * DAILY_FINE_CENTS;
        // Premium members pay half (integer division); regular members pay full
        long finalCents = isPremiumMember ? (baseCents / 2L) : baseCents;
        String tier = isPremiumMember ? "Premium 50% off" : "Standard rate";
        return formatCents(finalCents) + " (" + tier + ")";
    }

    public boolean isPremium() {
        return isPremium;
    }

    public String getName() {
        return name;
    }
}

public class LibraryFineSystem {
    public static void main(String[] args) {
        // Create books using all three overloaded constructors
        Book b1 = new Book("Clean Code");
        Book b2 = new Book("Effective Java", "Joshua Bloch");
        Book b3 = new Book("Design Patterns", "Gang of Four", "978-0201633610");

        Member standardMember = new Member("M-101", "Arjun", false);
        Member premiumMember = new Member("M-202", "Sneha", true);

        System.out.println("=== 1. Testing Overloaded borrow() Methods ===\n");

        // Exact match: borrow(Book)
        standardMember.borrow(b1);

        // Exact match: borrow(Book, int)
        standardMember.borrow(b2, 21);

        // Varargs match: borrow(Book...) -> selected when 2+ Book arguments are passed
        // Note: Passing 1 book (borrow(b1)) picks borrow(Book) because fixed-arity Phase 1
        // beats varargs Phase 3. Passing 2+ books or 0 books routes to borrow(Book...).
        premiumMember.borrow(b1, b2, b3);
        premiumMember.borrow(); // 0 arguments -> also routes to borrow(Book...)

        System.out.println("\n=== 2. Testing Overloaded calculateFine() (Widening & Exact Calls) ===\n");

        // Case A: Standard int argument
        // Chosen: calculateFine(int) -> exact match in Phase 1
        System.out.println("5 days overdue           : " + standardMember.calculateFine(5));

        // Case B: Widening from byte / short to int
        // Chosen: calculateFine(int)
        // Why: Both calculateFine(int) and calculateFine(long) are applicable via primitive
        // widening, but Java picks the MOST SPECIFIC supertype ('int' is narrower than 'long').
        byte overdueByte = 4;
        short overdueShort = 7;
        System.out.println("byte (4) days overdue    : " + standardMember.calculateFine(overdueByte));
        System.out.println("short (7) days overdue   : " + standardMember.calculateFine(overdueShort));

        // Case C: Widening from char to int
        // Chosen: calculateFine(int)
        // Why: 'char' ('\u0003' = 3) widens directly to 'int' (the closest primitive type).
        char overdueChar = 3;
        System.out.println("char (3) days overdue    : " + standardMember.calculateFine(overdueChar));

        // Case D: Explicit long argument (milliseconds)
        // Chosen: calculateFine(long) -> exact match in Phase 1
        long twoAndHalfDaysMs = (2L * 24 + 12) * 60 * 60 * 1000L; // 60 hours -> rounds up to 3 days
        System.out.println("60 hours overdue (ms)    : " + standardMember.calculateFine(twoAndHalfDaysMs));

        // Case E: Two-argument call (int, boolean)
        // Chosen: calculateFine(int, boolean) -> exact match
        System.out.println("6 days (Standard Member) : " + standardMember.calculateFine(6, standardMember.isPremium()));
        System.out.println("6 days (Premium Member)  : " + premiumMember.calculateFine(6, premiumMember.isPremium()));

        // Case F: Widening first argument in two-argument call: (byte, boolean)
        // Chosen: calculateFine(int, boolean) -> 'byte' widens to 'int'
        System.out.println("byte(5) + Premium flag   : " + premiumMember.calculateFine(overdueByte, true));
    }
}