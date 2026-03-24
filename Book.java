public class Book {
    private int bookId;
    private String title;
    private String category;
    private String author;
    private boolean isAvailable;
    private String reservedBy;

    public Book(int bookId, String title, String category, String author) {
        this.bookId = bookId;
        this.title = title;
        this.category = category;
        this.author = author;
        this.isAvailable = true;
        this.reservedBy = "None";
    }

    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public String getReservedBy() {
        return reservedBy;
    }

    public void reserve(String memberName) {
        this.isAvailable = false;
        this.reservedBy = memberName;
    }

    public void release() {
        this.isAvailable = true;
        this.reservedBy = "None";
    }

    @Override
    public String toString() {
        return "Book[ID: " + bookId + ", Title: " + title + ", Author: " + author + ", Status: " +
                (isAvailable ? "Available" : "Reserved by " + reservedBy) + "]";
    }
}
