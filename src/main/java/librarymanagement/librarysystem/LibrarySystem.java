package librarymanagement.librarysystem;

import librarymanagement.library.Book;
import librarymanagement.library.BookList;
import librarymanagement.member.User;
import librarymanagement.utils.BookReader;

import java.util.Scanner;

public class LibrarySystem {
    private Scanner scanner;
    BookList bookList;
    User user;

    public LibrarySystem(User user) {
        this.scanner = new Scanner(java.lang.System.in);
        this.user = user;
    }

    public void SystemFlow() {
        showSystemOptions();

        System.out.println("Please enter your option by typing 1-4.");
        String userInput = receiveInput();
    }

    private void showSystemOptions() {
        System.out.println("1: View current available books");
        System.out.println("2. Loan a book");
        System.out.println("3. View loaned book(s)");
        System.out.println("4. Return a book");
        System.out.println("5. Exit");
    }

    private String receiveInput() {
        return scanner.nextLine();
    }

    public void viewAllAvailableBooks() {
        String book_file = "books_data.csv";
        bookList = new BookList();
        BookReader.readCSV(book_file, bookList);

        for (Book book : bookList.getBookList()) {
            //Only show book that is not loaned by a user
            if (!book.isLoaned()) {
                System.out.println("ID: " + book.getId() + ", " + "Title: " + book.getTitle() + ", " + "Author: " + book.getAuthor() + ", " + "Genre: " + book.getGenre() + ", " + "Gub Genre: " + book.getSubGenre() + ", " + "Publisher: " + book.getPublisher());
                scanner.nextLine();
            }

        }
    }

    public void loanBook(int bookId) {
        //Add this book from the bookList to user's loaned book list
        user.addLoanedBook(bookList.getBookListElement(bookId));
        //Mark as true to represent loaned and will not be shown when view available books
        bookList.getBookListElement(bookId).setLoaned(true);
    }

    public void viewLoanedBooks() {
        //Index represent the id in loaned book
        int index = 1;
        for (Book book : user.getLoanedBooks()) {
            System.out.println("ID: " + index + ", " + "Title: " + book.getTitle() + ", " + "Author: " + book.getAuthor() + ", " + "Genre: " + book.getGenre() + ", " + "Gub Genre: " + book.getSubGenre() + ", " + "Publisher: " + book.getPublisher());
            scanner.nextLine();
        }
    }

    public void returnLoanedBook(int index) {
        //Set to false first then remove, otherwise unable to set to false after remove from the loaned list
        user.getLoanedBooksElement(index).setLoaned(false);
        user.removeLoanedBook(index);
    }

    public void pauseNextLine() {
        scanner.nextLine();
    }
}
