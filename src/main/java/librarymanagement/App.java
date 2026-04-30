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

        User user1 = new User(1, "Sam", "example@nology.com", "123");
        LibrarySystem libSystem = new LibrarySystem(user1);
        libSystem.systemFlow();
    }
}
