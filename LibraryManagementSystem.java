public class LibraryManagementSystem {

    public static void main(String[] args) {
        // Initialize the library with books and members
        Library.initializeLibrary();

        // Borrow and return books
        Library.borrowBook(1, 0);  // Member 0 borrows "The Great Gatsby"
        Library.borrowBook(1, 1);  // Member 1 is added to the waitlist
        Library.returnBook(1, 0);  // Member 0 returns "The Great Gatsby"
        Library.borrowBook(1, 1);  // Member 1 borrows "The Great Gatsby"

        // Display books by category
        Library.displayBooksByCategory("Fiction");

        // Display library state
        Library.displayLibrary();
    }
}
