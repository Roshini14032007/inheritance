class LibraryItem {
    int id;
    String title;
    int year;
    String type;
    String author;
    int pages;
    int edition;
    boolean isRestricted;
    int issueNumber;
    String publisher;

    static int totalItems = 0;

    // Full details constructor
    LibraryItem(int id, String title, int year, String type,
                String author, int pages, int edition,
                boolean isRestricted, int issueNumber, String publisher) {

        this.id = id;
        this.title = title;
        this.year = year;
        this.type = type;
        this.author = author;
        this.pages = pages;
        this.edition = edition;
        this.isRestricted = isRestricted;
        this.issueNumber = issueNumber;
        this.publisher = publisher;

        totalItems++;
    }

    // Placeholder constructor
    LibraryItem() {
        this(0, "Not Assigned", 0, "Book",
             "Not Assigned", 0, 0, false, 0, "Not Assigned");
    }

    // Copy constructor
    LibraryItem(LibraryItem item) {
        this(item.id, item.title, item.year, item.type,
             item.author, item.pages, item.edition,
             item.isRestricted, item.issueNumber, item.publisher);
    }

    // Calculate late fee
    double calculateLateFee(int days) {
        if (type.equalsIgnoreCase("ReferenceBook")) {
            return 0;
        } else if (type.equalsIgnoreCase("Book")) {
            return days * 2;
        } else if (type.equalsIgnoreCase("Magazine")) {
            return days * 1;
        }
        return 0;
    }

    // Display details
    void display(int days) {
        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Year: " + year);
        System.out.println("Type: " + type);

        if (type.equalsIgnoreCase("Book")) {
            System.out.println("Author: " + author);
            System.out.println("Pages: " + pages);
        } else if (type.equalsIgnoreCase("ReferenceBook")) {
            System.out.println("Author: " + author);
            System.out.println("Pages: " + pages);
            System.out.println("Edition: " + edition);
            System.out.println("Restricted: " + isRestricted);
        } else if (type.equalsIgnoreCase("Magazine")) {
            System.out.println("Issue Number: " + issueNumber);
            System.out.println("Publisher: " + publisher);
        }

        if (type.equalsIgnoreCase("ReferenceBook")) {
            System.out.println("Borrowing: Not Allowed");
        } else {
            System.out.println("Late Fee for " + days + " days: Rs." +
                               calculateLateFee(days));
        }

        System.out.println("--------------------------");
    }

    public static void main(String[] args) {

        LibraryItem book = new LibraryItem(
            101, "Java Programming", 2024, "Book",
            "James", 300, 0, false, 0, ""
        );

        LibraryItem reference = new LibraryItem(
            102, "Advanced Java", 2025, "ReferenceBook",
            "Robert", 500, 2, true, 0, ""
        );

        LibraryItem magazine = new LibraryItem(
            103, "Science Today", 2026, "Magazine",
            "", 0, 0, false, 15, "ABC Publications"
        );

        LibraryItem placeholder = new LibraryItem();

        LibraryItem copiedBook = new LibraryItem(book);

        LibraryItem[] items = {
            book, reference, magazine, placeholder, copiedBook
        };

        System.out.println("LIBRARY MANAGEMENT SYSTEM");
        System.out.println("==========================");

        for (LibraryItem item : items) {
            item.display(5);
        }

        System.out.println("Total Library Items Created: " + totalItems);
    }
}
