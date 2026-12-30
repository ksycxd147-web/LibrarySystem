package librarysystem;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library(5);

        Book book1 = new Book(1, "Java Programming", "Ahmed");
        Book book2 = new Book(2, "Database", "Ali");
        Book book3 = new Book(3, "Object Oriented Programming", "Mohammed");

        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);

        System.out.println("\nAll Books:");
        library.showBooks();

        Scanner input = new Scanner(System.in);
        try {
            System.out.print("\nEnter book ID: ");
            int id = input.nextInt();

            Book book = library.findBook(id);
            if (book != null) {
                System.out.println("\nBook found:");
                book.displayBook();

                System.out.println("\nBorrowing book:");
                book.borrowBook();
            } else {
                System.out.println("Book not found.");
            }
        } finally {
            input.close();
        }
    }
}