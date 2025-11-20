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
