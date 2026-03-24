import java.util.LinkedList;
import java.util.Queue;

public class Library {
    static final int MAX_BOOKS = 10;
    static final int MAX_MEMBERS = 10;
    static final int MAX_BORROW_LIMIT = 3;

    // Arrays to store books and members
    static Book[] books = new Book[MAX_BOOKS];
    static Member[] members = new Member[MAX_MEMBERS];

    // Waitlists for books (using LinkedLists for simplicity)
    static Queue<Member>[] waitlists = new Queue[MAX_BOOKS];

    // Initialize library with some books and members
    public static void initializeLibrary() {
        books[0] = new Book(1, "The Great Gatsby", "Fiction", "F. Scott Fitzgerald");
        books[1] = new Book(2, "1984", "Dystopian", "George Orwell");
        books[2] = new Book(3, "Introduction to Java", "Technology", "James Gosling");

        members[0] = new Member(101, "John Doe");
        members[1] = new Member(102, "Jane Smith");

        // Initialize waitlists
        for (int i = 0; i < MAX_BOOKS; i++) {
            waitlists[i] = new LinkedList<>();
        }
    }

    // Borrow a book
    public static void borrowBook(int bookId, int memberId) {
        if (bookId < 0 || bookId >= MAX_BOOKS || memberId < 0 || memberId >= MAX_MEMBERS) {
            System.out.println("Invalid book ID or member ID.");
            return;
        }

        Book book = books[bookId];
        Member member = members[memberId];

        if (book == null || member == null) {
            System.out.println("Book or Member not found.");
            return;
        }

        if (member.getBorrowedBooks().size() >= MAX_BORROW_LIMIT) {
            System.out.println("Member has reached the borrowing limit.");
            return;
        }

        if (book.isAvailable()) {
            member.borrowBook(book);
            book.reserve(member.getName());
            System.out.println("Book borrowed: " + book);
        } else {
            waitlists[bookId].offer(member);  // Add to the waitlist
            System.out.println("Book is reserved. Added to waitlist: " + member.getName());
        }
    }

    // Return a book
    public static void returnBook(int bookId, int memberId) {
        if (bookId < 0 || bookId >= MAX_BOOKS || memberId < 0 || memberId >= MAX_MEMBERS) {
            System.out.println("Invalid book ID or member ID.");
            return;
        }

        Book book = books[bookId];
        Member member = members[memberId];

        if (book == null || member == null) {
            System.out.println("Book or Member not found.");
            return;
        }

        if (!member.getBorrowedBooks().contains(book)) {
            System.out.println("Member hasn't borrowed this book.");
            return;
        }

        member.returnBook(book);
        book.release();
        System.out.println("Book returned: " + book);

        // Check if there are waitlisted members for this book
        if (!waitlists[bookId].isEmpty()) {
            Member nextMember = waitlists[bookId].poll();  // Remove the first member from the waitlist
            borrowBook(bookId, nextMember.getMemberId());
        }
    }

    // Display books by category
    public static void displayBooksByCategory(String category) {
        System.out.println("Books in category '" + category + "':");
        for (Book book : books) {
            if (book != null && book.getCategory().equals(category)) {
                System.out.println(book);
            }
        }
    }

    // Display library state
    public static void displayLibrary() {
        System.out.println("\nLibrary State:");
        System.out.println("Books:");
        for (Book book : books) {
            if (book != null) {
                System.out.println(book);
            }
        }

        System.out.println("\nMembers:");
        for (Member member : members) {
            if (member != null) {
                System.out.println("Member[ID: " + member.getMemberId() + ", Name: " + member.getName() + "]");
            }
        }
    }
}
