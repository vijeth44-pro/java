// Book.java
class Book {
    // Instance variables
    private int bookId;
    private String title;
    private String author;
    private double price;

    // Static variable to maintain the total number of books created
    private static int totalBooksCount = 0;

    // Parameterized Constructor
    public Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
        totalBooksCount++; // Increment count whenever a new object is instantiated
    }

    // Static method to get the total books count
    public static int getTotalBooksCount() {
        return totalBooksCount;
    }

    // Method to display book details
    public void displayInfo() {
        System.out.println("Book ID: " + bookId + " | Title: \"" + title + "\" | Author: " + author + " | Price: ₹" + price);
    }

    // Overloaded search method 1: Search by Book ID
    public boolean search(int searchId) {
        return this.bookId == searchId;
    }

    // Overloaded search method 2: Search by Title (Case-Insensitive)
    public boolean search(String searchTitle) {
        return this.title.equalsIgnoreCase(searchTitle);
    }

    // Method to accept another Book object and return the costlier one
    public Book getCostlierBook(Book otherBook) {
        if (this.price >= otherBook.price) {
            return this; // Returns current book object
        } else {
            return otherBook; // Returns the compared book object
        }
    }
}

// Main execution class
public class Main {
    public static void main(String[] args) {
        // 1. Creating multiple Book objects using the constructor
        Book book1 = new Book(101, "The Hobbit", "J.R.R. Tolkien", 499.50);
        Book book2 = new Book(102, "1984", "George Orwell", 350.00);
        Book book3 = new Book(103, "Effective Java", "Joshua Bloch", 850.00);

        // 2. Demonstrating the static member (Total books created)
        System.out.println("--- Total Books Created ---");
        System.out.println("Total Books: " + Book.getTotalBooksCount());
        System.out.println();

        // 3. Demonstrating display method
        System.out.println("--- Book Catalog ---");
        book1.displayInfo();
        book2.displayInfo();
        book3.displayInfo();
        System.out.println();

        // 4. Demonstrating Overloaded search() by ID
        System.out.println("--- Search by ID Testing ---");
        int searchId = 102;
        if (book2.search(searchId)) {
            System.out.println("Match Found! The book with ID " + searchId + " is verified.");
        } else {
            System.out.println("No match for ID: " + searchId);
        }
        System.out.println();

        // 5. Demonstrating Overloaded search() by Title
        System.out.println("--- Search by Title Testing ---");
        String searchTitle = "the hobbit"; // Testing case insensitivity
        if (book1.search(searchTitle)) {
            System.out.println("Match Found! The book title \"" + searchTitle + "\" exists.");
        } else {
            System.out.println("No match for title: " + searchTitle);
        }
        System.out.println();

        // 6. Demonstrating finding the costlier book
        System.out.println("--- Comparing Prices ---");
        System.out.println("Comparing \"" + book1.getCostlierBook(book2).getCostlierBook(book3).getCostlierBook(book1).search("1984") + "\""); // structural chain
        
        // Simpler comparison demonstration
        Book costlier = book1.getCostlierBook(book3);
        System.out.print("Between Book 1 and Book 3, the costlier one is: ");
        costlier.displayInfo();
    }
}
