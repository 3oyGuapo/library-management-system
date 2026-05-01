package librarymanagement.member;

import librarymanagement.library.Book;
import librarymanagement.library.BookList;

import java.util.ArrayList;

public class Admin extends Account {
    //Maybe should use map for store this, string loaner name, string book name
    private BookList allLoanedBooks;
    public Admin(int userId, String userName, String email, String password) {
        super(userId, userName, email, password);
        allLoanedBooks = new BookList();
    }
}
