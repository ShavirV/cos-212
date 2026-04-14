public class Library {
    Book firstBook;

    public Book returnBook(Book firstBook, String isbn, String title, String author) {
        // implement this function
    }

    public Book borrowBook(Book firstBook, String isbn, String title, String author) {
        // implement this function

    }

    public Book findLowestISBN(Book firstBook) {
        // implement this function
    }

    public boolean checkAvailability(Book firstBook, String isbn) {
        // implement this function
    }

    public String inorderPrint(Book root) {
        // implement this function
    }

    public String preorderPrint(Book root) {
        // implement this function
    }

    public String postorderPrint(Book root) {
        // implement this function
    }

    public int getShelfHeight(Book firstBook) {
        // implement this function
    }

    // Do not Change this function as it will negatively affect your marks
    @Override
    public String toString() {
        if (firstBook == null) {
            return "Library is empty.";
        }
        return firstBook.toString();
    }
}