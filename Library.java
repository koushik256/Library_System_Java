
import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books;
    private ArrayList<User> users;

    public Library() {
        books = new ArrayList<>();
        users = new ArrayList<>();
    }

    // Add a new book to the library
    public void addBook(Book book) {
        books.add(book);
    }

    // Remove a book from the library
    public void removeBook(String isbn) {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                books.remove(book);
                break;
            }
        }
    }

    // Search for a book
    public Book searchBook(String searchTerm) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(searchTerm) || book.getAuthor().equalsIgnoreCase(searchTerm)) {
                return book;
            }
        }
        return null;
    }

    // Issue a book to a user
    public void issueBook(User user, String isbn) {
        Book book = searchBook(isbn);
        if (book != null && book.isAvailable()) {
            user.issueBook(book);
        } else {
            System.out.println("Book is not available.");
        }
    }

    // Return a book
    public void returnBook(User user, String isbn) {
        Book book = searchBook(isbn);
        if (book != null && !book.isAvailable()) {
            user.returnBook(book);
        } else {
            System.out.println("Book not found or not issued.");
        }
    }

    // View all books
    public void viewBooks() {
        for (Book book : books) {
            System.out.println("Title: " + book.getTitle() + ", Author: " + book.getAuthor() + ", ISBN: " + book.getIsbn() + ", Available: " + book.isAvailable());
        }
    }
}
