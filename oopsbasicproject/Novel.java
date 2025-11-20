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
