package librarymanagement;

import librarymanagement.library.Book;
import librarymanagement.library.BookList;
import librarymanagement.utils.BookReader;
import java.util.Scanner;

public class App
{
    public static void main( String[] args ) {
        String book_file = "books_data.csv";
        BookList bookList = new BookList();
        BookReader.readCSV(book_file, bookList);

        Scanner scanner = new Scanner(System.in);

        for (Book book : bookList.getBookList()) {
            System.out.println(book.getId() + " " + book.getTitle() + " " + book.getAuthor() + " " + book.getGenre() + " " + book.getSubGenre() + " " + book.getPublisher());
            System.out.println();
            scanner.nextLine();
        }
    }
}
