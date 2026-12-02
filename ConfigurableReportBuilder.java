// =========================================================================
// Approach (a): Telescoping Constructors with Chaining
// =========================================================================
class TelescopingReport {
    private final String title;
    private final String author;
    private final int pages;
    private final String format;
    private final boolean colour;

    public TelescopingReport(String title) {
        this(title, "Anonymous", 10, "PDF", false);
    }

    public TelescopingReport(String title, String author) {
        this(title, author, 10, "PDF", false);
    }

    public TelescopingReport(String title, String author, int pages) {
        this(title, author, pages, "PDF", false);
    }

    public TelescopingReport(String title, String author, int pages, String format) {
        this(title, author, pages, format, false);
    }

    public TelescopingReport(String title, String author, int pages, String format, boolean colour) {
        this.title = title;
        this.author = author;
        this.pages = pages;
        this.format = format;
        this.colour = colour;
    }

    @Override
    public String toString() {
        return String.format("TelescopingReport[title='%s', author='%s', pages=%d, format='%s', colour=%b]",
                title, author, pages, format, colour);
    }
}

// =========================================================================
// Approach (b): Private Constructor + Static Factory Methods
// =========================================================================
class FactoryReport {
    private final String title;
    private final String author;
    private final int pages;
    private final String format;
    private final boolean colour;

    // Private constructor prevents direct instantiation and enforces factory usage
    private FactoryReport(String title, String author, int pages, String format, boolean colour) {
        this.title = title;
        this.author = author;
        this.pages = pages;
        this.format = format;
        this.colour = colour;
    }

    // Static Factory 1: Quick draft report with sensible defaults
    public static FactoryReport quick(String title) {
        return new FactoryReport(title, "Anonymous", 10, "PDF", false);
    }

    // Static Factory 2: Full report specifying title, author, and page count
    public static FactoryReport full(String title, String author, int pages) {
        return new FactoryReport(title, author, pages, "PDF", true);
    }

    // Static Factory 3: Complete customization
    public static FactoryReport custom(String title, String author, int pages, String format, boolean colour) {
        return new FactoryReport(title, author, pages, format, colour);
    }

    @Override
    public String toString() {
        return String.format("FactoryReport    [title='%s', author='%s', pages=%d, format='%s', colour=%b]",
                title, author, pages, format, colour);
    }
}

// =========================================================================
// Approach (c): Nested Static Builder Class
// =========================================================================
class BuilderReport {
    private final String title;
    private final String author;
    private final int pages;
    private final String format;
    private final boolean colour;

    private BuilderReport(Builder builder) {
        this.title = builder.title;
        this.author = builder.author;
        this.pages = builder.pages;
        this.format = builder.format;
        this.colour = builder.colour;
    }

    public static class Builder {
        // Required parameter
        private final String title;

        // Optional parameters initialized to default values
        private String author = "Anonymous";
        private int pages = 10;
        private String format = "PDF";
        private boolean colour = false;

        public Builder(String title) {
            if (title == null || title.isBlank()) {
                throw new IllegalArgumentException("Report title cannot be null or blank.");
            }
            this.title = title;
        }

        public Builder author(String author) {
            this.author = author;
            return this;
        }

        public Builder pages(int pages) {
            if (pages <= 0) {
                throw new IllegalArgumentException("Page count must be positive.");
            }
            this.pages = pages;
            return this;
        }

        public Builder format(String format) {
            this.format = format;
            return this;
        }

        public Builder colour(boolean colour) {
            this.colour = colour;
            return this;
        }

        public BuilderReport build() {
            return new BuilderReport(this);
        }
    }

    @Override
    public String toString() {
        return String.format("BuilderReport    [title='%s', author='%s', pages=%d, format='%s', colour=%b]",
                title, author, pages, format, colour);
    }
}

// =========================================================================
// Comparison & Driver Class
// =========================================================================
public class ConfigurableReportBuilder {


    public static void main(String[] args) {
        System.out.println("=== Creating the Exact Same Report Using All Three Approaches ===\n");

        // Target Report:
        // title = "Annual Financial Audit", author = "Meera Krishnan", pages = 48, format = "DOCX", colour = true

        // a) Telescoping Constructor
        TelescopingReport reportA = new TelescopingReport(
                "Annual Financial Audit", "Meera Krishnan", 48, "DOCX", true
        );

        // b) Static Factory Method
        FactoryReport reportB = FactoryReport.custom(
                "Annual Financial Audit", "Meera Krishnan", 48, "DOCX", true
        );

        // c) Nested Builder Pattern
        BuilderReport reportC = new BuilderReport.Builder("Annual Financial Audit")
                .author("Meera Krishnan")
                .pages(48)
                .format("DOCX")
                .colour(true)
                .build();

        System.out.println("a) " + reportA);
        System.out.println("b) " + reportB);
        System.out.println("c) " + reportC);

        System.out.println("\n=== Bonus: Demonstrating Shorthand Variants ===");
        System.out.println("Factory quick() : " + FactoryReport.quick("Weekly Standup Notes"));
        System.out.println("Factory full()  : " + FactoryReport.full("Q4 Strategy", "Vikram Rao", 32));
        System.out.println("Builder partial : " + new BuilderReport.Builder("Executive Summary")
                .colour(true) // Skips author, pages, and format cleanly without needing a custom overload!
                .build());
    }
}