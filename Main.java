import java.util.List;
import java.util.Scanner;

public class Main {
    private static Library library = new Library();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Welcome to " + Library.getLibraryName());
        
        // Load existing data
        LibraryFileHandler.loadFromFile(library);
        
        // Add sample books if library is empty
        if (library.getAllBooks().isEmpty()) {
            addSampleBooks();
        }

        boolean running = true;
        
        while (running) {
            displayMenu();
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    addNewBook();
                    break;
                case 2:
                    issueBook();
                    break;
                case 3:
                    returnBook();
                    break;
                case 4:
                    library.displayAllBooks();
                    break;
                case 5:
                    displayAvailableBooks();
                    break;
                case 6:
                    displayIssuedBooks();
                    break;
                case 7:
                    searchBook();
                    break;
                case 8:
                    library.displayAvailabilityStatus();
                    break;
                case 9:
                    LibraryFileHandler.saveToFile(library);
                    break;
                case 0:
                    LibraryFileHandler.saveToFile(library);
                    System.out.println("Thank you for using " + Library.getLibraryName());
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        
        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("\n========== LIBRARY MENU ==========");
        System.out.println("1. Add New Book");
        System.out.println("2. Issue Book");
        System.out.println("3. Return Book");
        System.out.println("4. Display All Books");
        System.out.println("5. Display Available Books");
        System.out.println("6. Display Issued Books");
        System.out.println("7. Search Book");
        System.out.println("8. View Availability Status");
        System.out.println("9. Save Data");
        System.out.println("0. Exit");
        System.out.println("==================================");
    }

    private static void addNewBook() {
        System.out.println("\n----- Add New Book -----");
        String isbn = getStringInput("Enter ISBN: ");
        String title = getStringInput("Enter Title: ");
        String author = getStringInput("Enter Author: ");
        
        Book book = new Book(isbn, title, author);
        library.addBook(book);
    }

    private static void issueBook() {
        System.out.println("\n----- Issue Book -----");
        String isbn = getStringInput("Enter ISBN of book to issue: ");
        library.issueBook(isbn);
    }

    private static void returnBook() {
        System.out.println("\n----- Return Book -----");
        String isbn = getStringInput("Enter ISBN of book to return: ");
        library.returnBook(isbn);
    }

    private static void displayAvailableBooks() {
        List<Book> available = library.getAvailableBooks();
        System.out.println("\n===== Available Books =====");
        if (available.isEmpty()) {
            System.out.println("No books available.");
        } else {
            for (Book book : available) {
                System.out.println(book);
            }
        }
    }

    private static void displayIssuedBooks() {
        List<Book> issued = library.getIssuedBooks();
        System.out.println("\n===== Issued Books =====");
        if (issued.isEmpty()) {
            System.out.println("No books currently issued.");
        } else {
            for (Book book : issued) {
                System.out.println(book);
            }
        }
    }

    private static void searchBook() {
        System.out.println("\n----- Search Book -----");
        System.out.println("1. Search by ISBN");
        System.out.println("2. Search by Title");
        int choice = getIntInput("Enter choice: ");
        
        if (choice == 1) {
            String isbn = getStringInput("Enter ISBN: ");
            Book book = library.searchByIsbn(isbn);
            if (book != null) {
                System.out.println("Found: " + book);
            } else {
                System.out.println("Book not found.");
            }
        } else if (choice == 2) {
            String title = getStringInput("Enter title keyword: ");
            List<Book> results = library.searchByTitle(title);
            if (results.isEmpty()) {
                System.out.println("No books found matching: " + title);
            } else {
                System.out.println("Found " + results.size() + " book(s):");
                for (Book book : results) {
                    System.out.println(book);
                }
            }
        }
    }

    private static void addSampleBooks() {
        System.out.println("Adding sample books...");
        library.addBook(new Book("978-0134685991", "Effective Java", "Joshua Bloch"));
        library.addBook(new Book("978-0596009205", "Head First Java", "Kathy Sierra"));
        library.addBook(new Book("978-0132350884", "Clean Code", "Robert C. Martin"));
        library.addBook(new Book("978-0201633610", "Design Patterns", "Gang of Four"));
        library.addBook(new Book("978-0137081073", "The Clean Coder", "Robert C. Martin"));
    }

    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a valid number.");
            scanner.next();
            System.out.print(prompt);
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        return value;
    }
}
