import java.util.TreeSet;
import java.util.NavigableSet;

public class Main {
    // TreeSet to store book titles in sorted order without duplicates
    private TreeSet<String> books;

    // Constructor
    public Main() {
        books = new TreeSet<>();
    }

    // Add a new book
    public boolean addBook(String title) {
        if (title == null || title.isEmpty()) {
            System.out.println("Invalid book title.");
            return false;
        }
        boolean added = books.add(title);
        if (added) {
            System.out.println("\"" + title + "\" added to the library.");
        } else {
            System.out.println("\"" + title + "\" already exists in the library.");
        }
        return added;
    }

    // Remove a book
    public boolean removeBook(String title) {
        boolean removed = books.remove(title);
        if (removed) {
            System.out.println("\"" + title + "\" removed from the library.");
        } else {
            System.out.println("\"" + title + "\" not found in the library.");
        }
        return removed;
    }

    // Check if a book is available
    public boolean isBookAvailable(String title) {
        boolean available = books.contains(title);
        System.out.println("\"" + title + "\" is " + (available ? "available." : "not available."));
        return available;
    }

    // Display all books in sorted order
    public void displayAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
            return;
        }
        System.out.println("Books in the library:");
        for (String book : books) {
            System.out.println(book);
        }
    }

    // Find all books that start with a specific letter
    public void findBooksStartingWith(char letter) {
        String start = String.valueOf(letter);
        String end = String.valueOf((char)(letter + 1));

        NavigableSet<String> subset = books.subSet(start, true, end, false);
        if (subset.isEmpty()) {
            System.out.println("No books starting with '" + letter + "'.");
        } else {
            System.out.println("Books starting with '" + letter + "':");
            for (String book : subset) {
                System.out.println(book);
            }
        }
    }

    // Main method for testing
    public static void main(String[] args) {
        LibraryManager library = new LibraryManager();

        library.addBook("Harry Potter");
        library.addBook("The Hobbit");
        library.addBook("Hamlet");
        library.addBook("Hitchhiker's Guide to the Galaxy");

        library.displayAllBooks();

        library.isBookAvailable("Hamlet");
        library.removeBook("Hamlet");
        library.isBookAvailable("Hamlet");

        library.findBooksStartingWith('H');
    }
}