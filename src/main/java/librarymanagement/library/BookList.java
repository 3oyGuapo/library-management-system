package librarymanagement.library;

import java.util.ArrayList;

public class BookList {
    private ArrayList<Book> bookList;

    public BookList() {
        bookList = new ArrayList<Book>();
    }

    public Book getBookListElement(int index) {
        return bookList.get(index);
    }

    public ArrayList<Book> getBookList() {
        return bookList;
    }

    public void setBookList(Book book) {
        bookList.add(book);
    }
}
