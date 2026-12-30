package librarysystem;

import java.util.ArrayDeque;
import java.util.Deque;

public class Library {
    private Book[] books;
    private int count;
    private Deque<String> actionHistory;
    private Deque<Integer> borrowQueue;

    public Library(int capacity) {
        books = new Book[capacity];
        count = 0;
        actionHistory = new ArrayDeque<>();
        borrowQueue = new ArrayDeque<>();
    }

    public void addBook(Book book) {
        if (count < books.length) {
            books[count++] = book;
            actionHistory.push("ADD Book ID: " + book.getId());
        } else {
            System.out.println("Library is full.");
        }
    }

    public void showBooks() {
        for (int i = 0; i < count; i++) {
            books[i].displayBook();
        }
    }

    public Book findBook(int id) {
        for (int i = 0; i < count; i++) {
            if (books[i].getId() == id) {
                return books[i];
            }
        }
        return null;
    }

    public void modifyBook(int id, String newTitle, String newAuthor) {
        Book book = findBook(id);
        if (book != null) {
            book.setTitle(newTitle);
            book.setAuthor(newAuthor);
            actionHistory.push("MODIFY Book ID: " + id);
            System.out.println("Book modified successfully.");
        } else {
            System.out.println("Book not found.");
        }
    }

    public void enqueueBorrowRequest(int bookId) {
        borrowQueue.addLast(bookId);
    }

    public Integer processNextBorrowRequest() {
        return borrowQueue.pollFirst();
    }

    public String undoLastAction() {
        return actionHistory.isEmpty() ? "No actions in history." : actionHistory.pop();
    }
}