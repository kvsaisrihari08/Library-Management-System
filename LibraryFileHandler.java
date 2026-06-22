import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class LibraryFileHandler {
    private static final String DATA_FILE = "library_data.txt";

    // Save all books to file
    public static void saveToFile(Library library) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(DATA_FILE))) {
            for (Book book : library.getAllBooks()) {
                writer.write(book.toFileFormat());
                writer.newLine();
            }
            System.out.println("Library data saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    // Load books from file
    public static void loadFromFile(Library library) {
        File file = new File(DATA_FILE);
        
        if (!file.exists()) {
            System.out.println("No saved data found. Starting with empty library.");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(DATA_FILE))) {
            String line;
            int count = 0;
            
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    Book book = Book.fromFileFormat(line);
                    if (book != null) {
                        library.getBooksMap().put(book.getIsbn(), book);
                        count++;
                    }
                }
            }
            System.out.println("Loaded " + count + " books from file.");
        } catch (IOException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }
}
