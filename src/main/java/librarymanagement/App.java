package librarymanagement;

import librarymanagement.library.Book;
import librarymanagement.library.BookList;
import librarymanagement.librarysystem.LibrarySystem;
import librarymanagement.member.User;
import librarymanagement.utils.BookReader;
import java.util.Scanner;

public class App
{
    public static void main( String[] args ) {
        /*
        String book_file = "books_data.csv";
        BookList bookList = new BookList();
        BookReader.readCSV(book_file, bookList);

        Scanner scanner = new Scanner(System.in);

        for (Book book : bookList.getBookList()) {
            System.out.println("ID: " + book.getId() + ", " + "Title: " + book.getTitle() + ", " + "Author: " + book.getAuthor() + ", " + "Genre: " + book.getGenre() + ", " + "Gub Genre: " + book.getSubGenre() + ", " + "Publisher: " + book.getPublisher());
            scanner.nextLine();
        }*/
        User user1 = new User(1, "Sam", "example@nology.com", "123");
        LibrarySystem libSystem = new LibrarySystem(user1);
        libSystem.systemFlow();
    }
}
