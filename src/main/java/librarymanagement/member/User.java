package librarymanagement.member;

import librarymanagement.library.Book;
import java.util.ArrayList;

public class User extends Account {
    private ArrayList<Book> loanedBooks;

    public User(int userId, String userName, String email, String password) {
        super(userId, userName, email, password);
        loanedBooks = new ArrayList<Book>();
    }

    public ArrayList<Book> getLoanedBooks() {
        return this.loanedBooks;
    }

    public Book getLoanedBooksElement(int index) {
        return this.loanedBooks.get(index - 1);
    }

    public void addLoanedBook(Book book) {
        this.loanedBooks.add(book);
    }

    public void removeLoanedBook(int index) {
        this.loanedBooks.remove(index - 1);
    }
}
