class LibraryManagement {
    String isbn;
    String title;
    String author;
    static int totalBooks = 0;

    static {
        System.out.println("Library book management system is ready.");
    }

    LibraryManagement(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        totalBooks++;
    }

    void display() {
        System.out.println("ISBN: " + isbn);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println();
    }

    public static void main(String[] args) {
        LibraryManagement b1 = new LibraryManagement("ISBN101", "Java Basics", "James");
        LibraryManagement b2 = new LibraryManagement("ISBN102", "Python Guide", "Guido");
        LibraryManagement b3 = new LibraryManagement("ISBN103", "C Programming", "Dennis");

        b1.display();
        b2.display();
        b3.display();

        System.out.println("Total Books: " + LibraryManagement.totalBooks);
    }
}
