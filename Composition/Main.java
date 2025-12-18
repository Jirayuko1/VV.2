package Composition;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        List<Book> books = new ArrayList<>();

        System.out.print("Input Book: ");
        String count = input.nextLine().toLowerCase();
        
        for (int i = 0; i < 3; i++) {
            System.out.print("Name Book : " );
            books.add(new Book(input.nextLine()));
        }

        Library library = new Library(books);

        System.out.println("--------------Book---------------------");
        library.showBooks();

    }
}