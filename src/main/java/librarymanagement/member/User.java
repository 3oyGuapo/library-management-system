package librarymanagement.member;

import librarymanagement.library.Book;
import librarymanagement.library.BookList;

import java.util.ArrayList;

public class User extends Account {
    private BookList loanedBooks;

    public User(int userId, String userName, String email, String password) {
        super(userId, userName, email, password);
        loanedBooks = new BookList();
    }

    public BookList getLoanedBooks() {
        return this.loanedBooks;
    }

    public Book getLoanedBooksElement(int index) {
        return this.loanedBooks.getBookListElement(index - 1);
    }

    public void addLoanedBook(Book book) {
        this.loanedBooks.setBookList(book);
    }

    public void removeLoanedBook(int index) {
        this.loanedBooks.removeBookListElement(index - 1);
    }
}
