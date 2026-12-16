abstract class LibraryItem {
    protected int id;
    protected String title;
    protected int year;
    private static int totalItems = 0;

    LibraryItem() {
        this(0, "Untitled", 0);
    }

    LibraryItem(int id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
        totalItems++;
    }

    LibraryItem(LibraryItem other) {
        this(other.id, other.title, other.year);
    }

    static int getTotalItems() {
        return totalItems;
    }

    abstract double lateFee(int days);

    abstract void display();
}

class Book extends LibraryItem {
    protected String author;
    protected int pages;

    Book() {
        super();
        author = "Unknown";
        pages = 0;
    }

    Book(int id, String title, int year, String author, int pages) {
        super(id, title, year);
        this.author = author;
        this.pages = pages;
    }

    Book(Book other) {
        super(other);
        this.author = other.author;
        this.pages = other.pages;
    }

    @Override
    double lateFee(int days) {
        return days * 2.0;
    }

    @Override
    void display() {
        System.out.println("Book: " + title + ", ID: " + id + ", Year: " + year);
        System.out.println("Author: " + author + ", Pages: " + pages);
    }
}

class ReferenceBook extends Book {
    private int edition;
    private boolean restricted;

    ReferenceBook(int id, String title, int year, String author, int pages,
                  int edition, boolean restricted) {
        super(id, title, year, author, pages);
        this.edition = edition;
        this.restricted = restricted;
    }

    @Override
    double lateFee(int days) {
        return restricted ? 0.0 : super.lateFee(days);
    }

    @Override
    void display() {
        super.display();
        System.out.println("Edition: " + edition + ", Restricted: " + restricted);
    }

    boolean canBeBorrowed() {
        return !restricted;
    }
}

class Magazine extends LibraryItem {
    private int issueNumber;
    private String publisher;

    Magazine() {
        super();
        issueNumber = 0;
        publisher = "Unknown";
    }

    Magazine(int id, String title, int year, int issueNumber, String publisher) {
        super(id, title, year);
        this.issueNumber = issueNumber;
        this.publisher = publisher;
    }

    Magazine(Magazine other) {
        super(other);
        this.issueNumber = other.issueNumber;
        this.publisher = other.publisher;
    }

    @Override
    double lateFee(int days) {
        return days * 1.0;
    }

    @Override
    void display() {
        System.out.println("Magazine: " + title + ", ID: " + id + ", Year: " + year);
        System.out.println("Issue Number: " + issueNumber + ", Publisher: " + publisher);
    }
}

public class Q10_LibraryManagement {
    public static void main(String[] args) {
        LibraryItem[] items = {
            new Book(1, "Java Basics", 2024, "James", 350),
            new ReferenceBook(2, "Computer Encyclopedia", 2023,
                              "Miller", 900, 3, true),
            new Magazine(3, "Tech Today", 2025, 12, "Tech Publications"),
            new Book()
        };

        for (LibraryItem item : items) {
            System.out.println("\\n--------------------");
            item.display();
            if (item instanceof ReferenceBook
                    && !((ReferenceBook) item).canBeBorrowed()) {
                System.out.println("Late Fee: Not applicable (reference-only item)");
            } else {
                System.out.println("Late Fee for 5 days: Rs. " + item.lateFee(5));
            }
        }

        System.out.println("\\nTotal library items created: "
            + LibraryItem.getTotalItems());
    }
}
