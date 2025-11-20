import java.util.*;

public class LibraryManagement {
    public static void main(String[] args) {
        List<Book> library = new ArrayList<>();

        TextBook t1 = new TextBook("Java Programming", "James Gosling", 2020, "Computer Science");
        Magazine m1 = new Magazine("Reader's Digest", "John Doe", 2024, 12);
        Novel n1 = new Novel("Harry Potter", "J.K. Rowling", 2010, "Fantasy");

        library.add(t1);
        library.add(m1);
        library.add(n1);

        for (Book book : library) {
            book.displayDetails();
            LibraryOperations actions = (LibraryOperations) book;
            actions.borrowBook();
            actions.returnBook();
        }
    }
}
