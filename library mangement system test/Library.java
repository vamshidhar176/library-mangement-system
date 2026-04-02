import java.util.*;

public class Library {
    private ArrayList<Book> books = new ArrayList<>();
    private HashMap<Integer, List<Book>> issuedBooks = new HashMap<>();

    // Add Book
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added.");
    }

    // Display Books
    public void displayBooks() {
        for (Book b : books) {
            b.display();
        }
    }

    // Issue Book
    public void issueBook(int memberId, int bookId) {
        for (Book b : books) {
            if (b.getBookId() == bookId && b.isAvailable()) {
                b.setAvailability(false);

                issuedBooks.putIfAbsent(memberId, new ArrayList<>());
                issuedBooks.get(memberId).add(b);

                System.out.println("Book issued.");
                return;
            }
        }
        System.out.println("Book not available.");
    }

    // Return Book
    public void returnBook(int memberId, int bookId) {
        if (issuedBooks.containsKey(memberId)) {
            List<Book> list = issuedBooks.get(memberId);

            for (Book b : list) {
                if (b.getBookId() == bookId) {
                    b.setAvailability(true);
                    list.remove(b);
                    System.out.println("Book returned.");
                    return;
                }
            }
        }
        System.out.println("Book not found.");
    }

    // Search (Polymorphism - Overloading)
    public void searchBook(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                b.display();
            }
        }
    }

    public void searchBook(String author, boolean byAuthor) {
        for (Book b : books) {
            if (byAuthor && b.getAuthor().equalsIgnoreCase(author)) {
                b.display();
            }
        }
    }
}