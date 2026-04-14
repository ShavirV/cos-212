public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Book Book1 = new Book("978045152493", "1984", "George Orwell");
        library.firstBook = Book1;
        library.returnBook(library.firstBook, "978006112008","To Kill a Mockingbird", "Harper Lee");
        System.out.println(library.toString());

    }
    
}
