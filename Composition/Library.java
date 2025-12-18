package Composition;

import java.util.List;

public class Library {
    private List<Book> books;

    public Library(List<Book> books) {
        this.books = books;
    }

    public void showBooks() {
        for (Book book : books) {
            book.display();
        }
    }
}