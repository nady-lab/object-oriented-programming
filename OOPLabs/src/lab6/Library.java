package lab6;

import java.util.ArrayList;

// Supplied code: use this class without changing it.
public class Library {
    private ArrayList<LibraryItem> items = new ArrayList<>();
    private int nextId = 1;

    public void addBook(String title, String author) {
        Book book = new Book(nextId, title, author);
        items.add(book);
        nextId++;
    }

    public void listItems() {
        if (items.isEmpty()) {
            System.out.println("No books in the library.");
        } else {
            for (LibraryItem item : items) {
                System.out.println(item);
            }
        }
    }
}
