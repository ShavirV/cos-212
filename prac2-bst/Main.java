
// public class Main {
//     public static void main(String[] args) {
//         Library library = new Library();
//         Book Book1 = new Book("978045152493", "1984", "George Orwell");
//         library.firstBook = Book1;
//         library.returnBook(library.firstBook, "978006112008", "To Kill a Mockingbird", "Harper Lee");
//         library.returnBook(library.firstBook, "11111", "aaa", "aaa");
//         library.returnBook(library.firstBook, "2222", "vvv", "vvv");
//         //library.borrowBook(library.firstBook, "978006112008", "To Kill a Mockingbird", "Harper Lee");
//         System.out.println(library.inorderPrint(library.firstBook));
//         System.out.println(library.toString());
//     }
// }
public class Main {

    public static void main(String[] args) {
        // Create the Library instance
        Library library = new Library();

        // Test case 1: Add the first book when library is empty
        System.out.println("Adding first book...");
        library.firstBook = library.returnBook(library.firstBook, "1234", "aaaa", "Bboby");
        printLibraryState(library);

        // Test case 2: Add a book to the library
        System.out.println("\nAdding second book...");
        library.returnBook(library.firstBook, "67890", "dsa", "Joe M");
        printLibraryState(library);

        // Test case 3: Add another book (This will be placed in the right of first book)
        System.out.println("\nAdding third book...");
        library.returnBook(library.firstBook, "54321", "Algorithms", "Robert Brown");
        printLibraryState(library);

        // Test case 4: Borrow a book (delete it from the library)
        System.out.println("\nBorrowing book with ISBN 67890...");
        library.borrowBook(library.firstBook, "67890", "Data Structures", "Jane Smith");
        printLibraryState(library);

        // Test case 5: Check availability of a book (ISBN 12345)
        System.out.println("\nChecking availability of book with ISBN 12345...");
        boolean isAvailable = library.checkAvailability(library.firstBook, "12345");
        System.out.println("Availability: " + (isAvailable ? "Available" : "Not Available"));

        // Test case 6: Check availability of a book (ISBN 67890)
        System.out.println("\nChecking availability of book with ISBN 67890...");
        isAvailable = library.checkAvailability(library.firstBook, "67890");
        System.out.println("Availability: " + (isAvailable ? "Available" : "Not Available"));

        // Test case 7: Print library in Inorder (ascending order by ISBN)
        System.out.println("\nPrinting library in Inorder (ascending):");
        System.out.println(library.inorderPrint(library.firstBook));

        // Test case 8: Print library in Preorder
        System.out.println("\nPrinting library in Preorder:");
        System.out.println(library.preorderPrint(library.firstBook));

        // Test case 9: Print library in Postorder
        System.out.println("\nPrinting library in Postorder:");
        System.out.println(library.postorderPrint(library.firstBook));

        // Test case 10: Print the shelf height
        System.out.println("\nLibrary shelf height: " + library.getShelfHeight(library.firstBook));

        library.returnBook(library.firstBook, "1234", "Skibidi Survival Guide", "Sigma Tuber");
        library.returnBook(library.firstBook, "67890", "Rizzonomics 101", "Dr. Based");
        library.returnBook(library.firstBook, "54321", "Ohio Lore Compendium", "Walter Grindton");
        library.returnBook(library.firstBook, "0000", "The Backrooms Cookbook", "NPC-42");
        library.returnBook(library.firstBook, "99999", "GigaChad Manifesto", "Maxwell Flex");

        library.borrowBook(library.firstBook, "67890", "Rizzonomics 101", "Dr. Based");
        library.firstBook = library.borrowBook(library.firstBook, "1234", "Skibidi Survival Guide", "Sigma Tuber");

        library.checkAvailability(library.firstBook, "0000");
        library.checkAvailability(library.firstBook, "67890");

        library.inorderPrint(library.firstBook);
        library.preorderPrint(library.firstBook);
        library.postorderPrint(library.firstBook);

        library.getShelfHeight(library.firstBook);

        String[] testISBNs = {"54321", "0000", "99999"};
        for (String isbn : testISBNs) {
            library.firstBook = library.borrowBook(library.firstBook, isbn, "", "");
        }

        library.firstBook = library.borrowBook(library.firstBook, "0000", "", "");
        library.getShelfHeight(library.firstBook);

        Library empty = new Library();
        empty.getShelfHeight(null);
        empty.borrowBook(null, null, null, null);

    }

    // Utility method to print the current state of the library (Inorder)
    private static void printLibraryState(Library library) {
        System.out.println("Current library in Inorder:");
        System.out.println(library.inorderPrint(library.firstBook));
    }
}
