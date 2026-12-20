package lab6;

// Test driver: creates objects, calls methods and prints results to check.
public class LibraryApp {
    public static void main(String[] args) {
        Library library = new Library();

        System.out.println("--- Empty library ---");
        library.listItems();

        library.addBook("The Hobbit", "J.R.R. Tolkien");
        // TODO 1: Add two more books using the example above.
        library.addBook("The Hobbit", "J.R.R. Tolkien");
        library.addBook("The Hobbit", "J.R.R. Tolkien");

        System.out.println("--- Library books ---");
        // TODO 2: List the books. Check for three books with IDs 1, 2 and 3.
        library.listItems();

        // A separate test object; it is not added to the library collection.
        Book testBook = new Book(99, "Matilda", "Roald Dahl");

        System.out.println("--- New test book ---");
        System.out.println(testBook);
        System.out.println("Borrowed: " + testBook.isBorrowed());

        System.out.println("--- Borrow as Alice ---");
        testBook.borrow("Alice");
        System.out.println(testBook);
        System.out.println("Borrowed: " + testBook.isBorrowed());
        
        // TODO 3: Print the result of testBook.toDataString().
        System.out.println(testBook.toDataString());
        
        // Optional: Try borrowing as Bob here. Alice must remain the borrower.

        System.out.println("--- Return the book ---");
        // TODO 4: Return the book, then print the book and its borrowed status.
        testBook.giveBack();
        System.out.println(testBook);
        System.out.println("Borrowed: " + testBook.isBorrowed());
        
        // TODO 5: Print toDataString() again. Check that the borrower name is empty.
        System.out.println(testBook.toDataString());
        // Optional: Try returning the book again. It should remain available.
    }
}
