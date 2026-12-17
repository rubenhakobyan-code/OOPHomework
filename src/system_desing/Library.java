package system_desing;

public class Library {
    protected String libraryName;
    private Book[] books = new Book[10];
    private int count = 0;

    public Library(String libraryName) {
        this.libraryName = libraryName;
    }

    public void addBook(Book book) {
        if (count == books.length) {
            System.out.println("Library is full");
            return;
        }
        books[count] = book;
        count++;
    }

    void showBooks() {
        System.out.println("Library: " + libraryName);
        for (int i = 0; i < count; i++) {
            System.out.println("  " + books[i]);
        }
    }
}
