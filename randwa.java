
// User-defined Exception 1
class BookNotAvailableException extends Exception {
    BookNotAvailableException(String message) {
        super(message);
    }
}

// User-defined Exception 2
class BorrowingLimitExceededException extends Exception {
    BorrowingLimitExceededException(String message) {
        super(message);
    }
}

// Library class
class Library {

    int bookID;
    String bookName;
    int studentID;
    String studentName;
    int availableCopies;

    int booksBorrowed = 0;

    // Constructor
    Library(int bid, String bname, int sid,
            String sname, int copies) {

        bookID = bid;
        bookName = bname;
        studentID = sid;
        studentName = sname;
        availableCopies = copies;
    }

    // Method to borrow a book
    void borrowBook()
        throws BookNotAvailableException,
               BorrowingLimitExceededException {

        // Check borrowing limit
        if (booksBorrowed >= 3) {
            throw new BorrowingLimitExceededException(
                "Borrowing limit exceeded! Maximum 3 books allowed."
            );
        }

        // Check book availability
        if (availableCopies <= 0) {
            throw new BookNotAvailableException(
                "Book is not available in the library."
            );
        }

        // Successful borrowing
        availableCopies--;
        booksBorrowed++;

        System.out.println("Book borrowed successfully!");
    }

    // Display borrowing details
    void displayDetails() {

        System.out.println("Book ID: " + bookID);
        System.out.println("Book Name: " + bookName);
        System.out.println("Student ID: " + studentID);
        System.out.println("Student Name: " + studentName);
        System.out.println("Available Copies: " + availableCopies);
        System.out.println("Books Borrowed: " + booksBorrowed);
    }
}

// Main class
class randwa {

    public static void main(String[] args) {

        Library L = new Library(
            101, "Java Programming", 501,
            "Vijeth", 5
        );

        // Attempt to borrow books four times
        for (int i = 1; i <= 4; i++) {

            try {
                System.out.println("\nBorrowing Attempt: " + i);

                L.borrowBook();

                L.displayDetails();
            }

            catch (BookNotAvailableException e) {
                System.out.println(e.getMessage());
            }

            catch (BorrowingLimitExceededException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
