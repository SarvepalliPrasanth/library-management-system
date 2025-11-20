
import java.util.List;

import java.util.*;

public class li{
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
class Magazine extends Book implements LibraryOperations {
    private int issueNumber;

    public Magazine(String title, String author, int year, int issueNumber) {
        super(title, author, year);
        this.issueNumber = issueNumber;
    }

    @Override
    void displayDetails() {
        System.out.println("\n Magazine Details:");
        System.out.println("Title: " + getTitle());
        System.out.println("Author: " + getAuthor());
        System.out.println("Year: " + getYearOfPublication());
        System.out.println("Issue Number: " + issueNumber);
    }

    @Override
    public void borrowBook() {
        System.out.println(" This magazine can be borrowed for 7 days.");
    }

    @Override
    public void returnBook() {
        System.out.println(" Magazine returned successfully");
    }
}
interface LibraryOperations {
    void borrowBook();
    void returnBook();
}
class Novel extends Book implements LibraryOperations {
    private String genre;

    public Novel(String title, String author, int year, String genre) {
        super(title, author, year);
        this.genre = genre;
    }

    @Override
    void displayDetails() {
        System.out.println("\n Novel Details:");
        System.out.println("Title: " + getTitle());
        System.out.println("Author: " + getAuthor());
        System.out.println("Year: " + getYearOfPublication());
        System.out.println("Genre: " + genre);
    }

    @Override
    public void borrowBook() {
        System.out.println(" This novel can be borrowed for 10 days.");
    }

    @Override
    public void returnBook() {
        System.out.println(" Novel returned successfully!");
    }
}
class TextBook extends Book implements LibraryOperations {
    private String subject;

    public TextBook(String title, String author, int year, String subject) {
        super(title, author, year);
        this.subject = subject;
    }

    @Override
    void displayDetails() {
        System.out.println("\n TextBook Details:");
        System.out.println("Title: " + getTitle());
        System.out.println("Author: " + getAuthor());
        System.out.println("Year: " + getYearOfPublication());
        System.out.println("Subject: " + subject);
    }

    @Override
    public void borrowBook() {
        System.out.println(" This textbook can be borrowed for 15 days.");
    }

    @Override
    public void returnBook() {
        System.out.println(" Textbook returned successfully!");
    }
}

abstract class Book {
    private String title;
    private String author;
    private int yearOfPublication;

    public Book(String title, String author, int yearOfPublication) {
        this.title = title;
        this.author = author;
        this.yearOfPublication = yearOfPublication;
    }

    public String getTitle()
     { 
        return title;
     }
    public void setTitle(String title)
     {
        this.title = title;
         }

    public String getAuthor()
     { 
        return author;
     }
    public void setAuthor(String author)
     { 
        this.author = author;
     }

    public int getYearOfPublication()
     { 
        return yearOfPublication; 
    }
    public void setYearOfPublication(int yearOfPublication)
     { 
        this.yearOfPublication = yearOfPublication;
     }

    abstract void displayDetails();
}