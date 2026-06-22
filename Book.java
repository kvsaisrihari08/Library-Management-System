public class Book {
    private String isbn;
    private String title;
    private String author;
    private boolean isAvailable;

    public Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.isAvailable = true; // New books are available by default
    }

    // Getters and Setters
    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    @Override
    public String toString() {
        return String.format("ISBN: %s | Title: %s | Author: %s | %s",
                isbn, title, author, isAvailable ? "Available" : "Issued");
    }

    // Format for file storage
    public String toFileFormat() {
        return isbn + "," + title + "," + author + "," + isAvailable;
    }

    // Create Book from file line
    public static Book fromFileFormat(String line) {
        String[] parts = line.split(",");
        if (parts.length == 4) {
            Book book = new Book(parts[0], parts[1], parts[2]);
            book.setAvailable(Boolean.parseBoolean(parts[3]));
            return book;
        }
        return null;
    }
}
