package librarymanagement.library;

import java.util.ArrayList;

public class BookList {
    private ArrayList<Book> bookList;

    public BookList() {
        bookList = new ArrayList<Book>();
    }

    public Book getBookListElement(int index) {
        return this.bookList.get(index - 1);
    }

    public ArrayList<Book> getBookList() {
        return this.bookList;
    }

    public void setBookList(Book book) {
        this.bookList.add(book);
    }

    public void removeBookListElement(int index) {
        this.bookList.remove(index);
    }
}
