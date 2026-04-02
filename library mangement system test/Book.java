public class Book {
    private int bookId;
    private String title;
    private String author;
    private boolean availability;

    // Constructor
    public Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.availability = true;
    }

    // Getters & Setters
    public int getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isAvailable() { return availability; }

    public void setAvailability(boolean availability) {
        this.availability = availability;
    }

    public void display() {
        System.out.println(bookId + " | " + title + " | " + author + " | " +
                (availability ? "Available" : "Issued"));
    }
}