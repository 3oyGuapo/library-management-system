package librarymanagement.member;

import librarymanagement.library.Book;

import java.util.ArrayList;

public class Admin extends Account {
    private ArrayList<Book> allLoanedBooks;
    public Admin(int userId, String userName, String email, String password) {
        super(userId, userName, email, password);
        allLoanedBooks = new ArrayList<Book>();
    }
}
