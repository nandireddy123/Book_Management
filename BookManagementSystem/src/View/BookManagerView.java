package View;

import Model.Book;
import java.util.List;
import java.util.Scanner;
import Controller.BookController;

public class BookManagerView {
    private BookController controller;
    private Scanner scanner;

    public BookManagerView(BookController controller) {
        this.controller = controller;
        this.scanner = new Scanner(System.in);
    }

    public void displayBookList() {
        List<Book> books = controller.getBookList();
        System.out.println("Book List:");
        for (int i = 0; i < books.size(); i++) {
            Book book = books.get(i);
            System.out.println((i + 1) + ". " + book.getTitle() + " by " + book.getAuthor()
                    + " (ISBN: " + book.getIsbn() + ")"
                    + (book.isAvailable() ? " - Available" : " - Issued"));
        }
    }

    public void addBook() {
        System.out.print("Enter book title: ");
        String title = scanner.nextLine();
        System.out.print("Enter author: ");
        String author = scanner.nextLine();
        System.out.print("Enter ISBN: ");
        String isbn = scanner.nextLine();

        Book book = new Book(title, author, isbn);
        controller.addBook(book);
        System.out.println("Book added successfully!");
    }

    public void issueBook() {
        System.out.print("Enter the index of the book to issue: ");
        int index = scanner.nextInt() - 1;
        scanner.nextLine(); // consume newline
        controller.issueBook(index);
        System.out.println("Book issued (if available)!");
    }

    public void displayMenu() {
        while (true) {
            System.out.println("\nBook Management Menu:");
            System.out.println("1. Display Book List");
            System.out.println("2. Add New Book");
            System.out.println("3. Issue Book");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    displayBookList();
                    break;
                case 2:
                    addBook();
                    break;
                case 3:
                    issueBook();
                    break;
                case 4:
                    System.out.println("Exiting Book Management System. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
