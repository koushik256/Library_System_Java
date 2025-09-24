
import java.util.ArrayList;

public class User {
    private String name;
    private int membershipId;
    private ArrayList<Book> issuedBooks;

    public User(String name, int membershipId) {
        this.name = name;
        this.membershipId = membershipId;
        this.issuedBooks = new ArrayList<>();
    }

    public void issueBook(Book book) {
        issuedBooks.add(book);
        book.setAvailable(false);
    }

    public void returnBook(Book book) {
        issuedBooks.remove(book);
        book.setAvailable(true);
    }

    // Getters and Setters
    public String getName() { return name; }
    public int getMembershipId() { return membershipId; }
}
