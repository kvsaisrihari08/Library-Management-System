import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;

public class Library {
    // HashMap to store books with ISBN as key
    private HashMap<String, Book> books;
    
    // Static variable to track total books across all library instances
    private static int totalBooksInSystem = 0;
    
    // Static variable for library name
    private static String libraryName = "City Public Library";

    public Library() {
        this.books = new HashMap<>();
    }

    // Static method to get library name
    public static String getLibraryName() {
        return libraryName;
    }

    // Static method to set library name
    public static void setLibraryName(String name) {
        libraryName = name;
    }

    // Static method to get total books count
    public static int getTotalBooksInSystem() {
        return totalBooksInSystem;
    }

    // Add a book to the library
    public boolean addBook(Book book) {
        if (book == null || book.getIsbn() == null) {
            System.out.println("Invalid book data.");
            return false;
        }
        
        if (books.containsKey(book.getIsbn())) {
            System.out.println("Book with ISBN " + book.getIsbn() + " already exists.");
            return false;
        }
        
        books.put(book.getIsbn(), book);
        totalBooksInSystem++;
        System.out.println("Book added successfully: " + book.getTitle());
        return true;
    }

    // Issue a book
    public boolean issueBook(String isbn) {
        Book book = books.get(isbn);
        
        if (book == null) {
            System.out.println("Book not found with ISBN: " + isbn);
            return false;
        }
        
        if (!book.isAvailable()) {
            System.out.println("Book is already issued: " + book.getTitle());
            return false;
        }
        
        book.setAvailable(false);
        System.out.println("Book issued successfully: " + book.getTitle());
        return true;
    }

    // Return a book
    public boolean returnBook(String isbn) {
        Book book = books.get(isbn);
        
        if (book == null) {
            System.out.println("Book not found with ISBN: " + isbn);
            return false;
        }
        
        if (book.isAvailable()) {
            System.out.println("Book was not issued: " + book.getTitle());
            return false;
        }
        
        book.setAvailable(true);
        System.out.println("Book returned successfully: " + book.getTitle());
        return true;
    }

    // Search book by ISBN
    public Book searchByIsbn(String isbn) {
        return books.get(isbn);
    }

    // Search books by title (returns list as multiple books can have similar titles)
    public List<Book> searchByTitle(String title) {
        List<Book> result = new ArrayList<>();
        for (Book book : books.values()) {
            if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
                result.add(book);
            }
        }
        return result;
    }

    // Get all available books
    public List<Book> getAvailableBooks() {
        List<Book> available = new ArrayList<>();
        for (Book book : books.values()) {
            if (book.isAvailable()) {
                available.add(book);
            }
        }
        return available;
    }

    // Get all issued books
    public List<Book> getIssuedBooks() {
        List<Book> issued = new ArrayList<>();
        for (Book book : books.values()) {
            if (!book.isAvailable()) {
                issued.add(book);
            }
        }
        return issued;
    }

    // Get all books
    public Collection<Book> getAllBooks() {
        return books.values();
    }

    // Get the books HashMap (for file operations)
    public HashMap<String, Book> getBooksMap() {
        return books;
    }

    // Display all books
    public void displayAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
            return;
        }
        
        System.out.println("\n===== All Books in " + libraryName + " =====");
        for (Book book : books.values()) {
            System.out.println(book);
        }
        System.out.println("Total books: " + books.size());
    }

    // Display availability status
    public void displayAvailabilityStatus() {
        System.out.println("\n===== Availability Status =====");
        System.out.println("Available: " + getAvailableBooks().size());
        System.out.println("Issued: " + getIssuedBooks().size());
        System.out.println("Total: " + books.size());
    }
}
