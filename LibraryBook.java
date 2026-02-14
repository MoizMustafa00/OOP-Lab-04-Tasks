package Lab_04_Tasks;

public class LibraryBook {
    String bookTitle;
    double price;

    LibraryBook() {
        bookTitle = "Unknown";
        price = 0;
    }

    LibraryBook(String title) {
        this.bookTitle = title;
        price = 500;
    }

    LibraryBook(String title, double pri) {
        this.bookTitle = title;
        this.price = pri;
    }

    void display() {
        System.out.println("Book Title: " + bookTitle);
        System.out.println("Book Price: " + price);
    }

    public static void main(String[] args) {
        LibraryBook book1 = new LibraryBook();
        book1.display();
        LibraryBook book2 = new LibraryBook("Harry Potter");
        book2.display();
        LibraryBook book3 = new LibraryBook("Sherlock Holmes", 4500);
        book3.display();
    }
}