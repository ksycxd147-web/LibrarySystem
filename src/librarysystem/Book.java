package librarysystem;

public class Book implements Borrowable {
    private int id;
    private String title;
    private String author;
    private boolean borrowed;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.borrowed = false;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    @Override
    public void borrowBook() {
        if (!borrowed) {
            borrowed = true;
            System.out.println("Book borrowed successfully.");
        } else {
            System.out.println("Book is already borrowed.");
        }
    }

    @Override
    public void returnBook() {
        if (borrowed) {
            borrowed = false;
            System.out.println("Book returned successfully.");
        } else {
            System.out.println("Book is not borrowed.");
        }
    }

    public void displayBook() {
        System.out.println(id + " | " + title + " | " + author + " | " + (borrowed ? "Borrowed" : "Available"));
    }
}