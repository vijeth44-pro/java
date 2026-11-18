
import java.util.Scanner;

class Book {
    int bookid;
    String bookname;
    String author;
    int no_pages;
    double price;

    void accept(Scanner sc) {
        System.out.print("Enter book ID: ");
        bookid = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter book name: ");
        bookname = sc.nextLine();

        System.out.print("Enter author: ");
        author = sc.nextLine();

        System.out.print("Enter number of pages: ");
        no_pages = sc.nextInt();

        System.out.print("Enter price: ");
        price = sc.nextDouble();
    }

    void display() {
        System.out.println("Book ID: " + bookid);
        System.out.println("Book Name: " + bookname);
        System.out.println("Author: " + author);
        System.out.println("Pages: " + no_pages);
        System.out.println("Price: " + price);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of books: ");
        int n = sc.nextInt();
        sc.nextLine();

        Book books[] = new Book[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details of book " + (i + 1));
            books[i] = new Book();
            books[i].accept(sc);
        }

        // Find the most expensive book
        int maxIndex = 0;

        for (int i = 1; i < n; i++) {
            if (books[i].price > books[maxIndex].price) {
                maxIndex = i;
            }
        }

        System.out.println("\nMost expensive book:");
        System.out.println("Book Name: " + books[maxIndex].bookname);
        System.out.println("Book ID: " + books[maxIndex].bookid);
        System.out.println("Price: " + books[maxIndex].price);

        // Display books written by the same author
        System.out.print("\nEnter author name to search: ");
        String searchAuthor = sc.nextLine();

        System.out.println("\nBooks written by " + searchAuthor + ":");

        boolean found = false;

        for (int i = 0; i < n; i++) {
            if (books[i].author.equalsIgnoreCase(searchAuthor)) {
                books[i].display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No books found for this author.");
        }

        sc.close();
    }
}
