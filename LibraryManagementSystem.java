import java.util.ArrayList;
import java.util.Scanner;


class Book {
    private String title;
    private String author;
    private boolean available;


    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.available = true;
    }


    public String getTitle() {
        return title;
    }


    public String getAuthor() {
        return author;
    }


    public boolean isAvailable() {
        return available;
    }


    public void setAvailable(boolean available) {
        this.available = available;
    }
}


class Library {
    private ArrayList<Book> books;


    public Library() {
        this.books = new ArrayList<>();
    }


    public void addBook(Book book) {
        books.add(book);
    }


    public void displayAvailableBooks() {
        System.out.println("Available Books:");
        for (Book book : books) {
            if (book.isAvailable()) {
                System.out.println("Title: " + book.getTitle() + ", Author: " + book.getAuthor());
            }
        }
    }


    public Book borrowBook(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title) && book.isAvailable()) {
                book.setAvailable(false);
                return book;
            }
        }
        return null;
    }


    public void returnBook(Book book) {
        book.setAvailable(true);
    }
}


public class LibraryManagementSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Library library = new Library();


        // Adding some initial books to the library
        library.addBook(new Book("Java Programming", "John Doe"));
        library.addBook(new Book("Python Basics", "Jane Smith"));


        while (true) {
            System.out.println("\nWelcome to Library Management System");
            System.out.println("1. Display Available Books");
            System.out.println("2. Borrow a Book");
            System.out.println("3. Return a Book");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");


            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline character


            switch (choice) {
                case 1:
                    library.displayAvailableBooks();
                    break;
                case 2:
                    System.out.print("Enter the title of the book you want to borrow: ");
                    String borrowTitle = scanner.nextLine();
                    Book borrowedBook = library.borrowBook(borrowTitle);
                    if (borrowedBook != null) {
                        System.out.println("You have borrowed: " + borrowedBook.getTitle());
                    } else {
                        System.out.println("Book not available or does not exist.");
                    }
                    break;
                case 3:
                    System.out.print("Enter the title of the book you want to return: ");
                    String returnTitle = scanner.nextLine();
                    Book bookToReturn = new Book(returnTitle, "");
                    library.returnBook(bookToReturn);
                    System.out.println("Book returned successfully.");
                    break;
                case 4:
                    System.out.println("Thank you for using Library Management System. Goodbye!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 4.");
            }
        }
    }
}

