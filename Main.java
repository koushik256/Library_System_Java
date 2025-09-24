
public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Book book1 = new Book("Java Basics", "John Doe", "123456");
        Book book2 = new Book("Advanced Java", "Jane Smith", "654321");

        library.addBook(book1);
        library.addBook(book2);

        User user1 = new User("Alice", 101);
        library.issueBook(user1, "123456");

        library.viewBooks();
        library.returnBook(user1, "123456");
        library.viewBooks();
    }
}
