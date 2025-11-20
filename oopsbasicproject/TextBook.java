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
