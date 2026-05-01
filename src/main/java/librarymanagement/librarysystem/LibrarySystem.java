package librarymanagement.librarysystem;

import librarymanagement.library.Book;
import librarymanagement.library.BookList;
import librarymanagement.member.User;
import librarymanagement.utils.BookReader;
import librarymanagement.utils.BookWriter;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class LibrarySystem {
    private Scanner scanner;
    private BookList bookList;
    private User user;
    private boolean userExit;
    private String book_data = "books_data.csv";
    private String save_path = "data/";
    private String save_path_userName = "loaned_books.csv";
    private String book_file = "data/books_data_status.csv";
    Path path;

    public LibrarySystem(User user) {
        loadBookIntoList();
        this.scanner = new Scanner(System.in);
        this.user = user;
        userExit = false;
    }


    public void systemFlow() {

        while (!userExit) {
            showSystemOptions();
            System.out.println("Please enter your option by typing 0-4.");
            String userInput = receiveInput();

            switch (userInput) {
                case "1":
                    viewAllAvailableBooks();
                    break;
                case "2":
                    System.out.println("Please enter the book id you want to loan");
                    loanBook(Integer.parseInt(receiveInput()));
                    saveBookData();
                    saveUserLoanedBooks();
                    break;
                case "3":
                    viewLoanedBooks();
                    break;
                case "4":
                    returnLoanedBook();
                    saveBookData();
                    saveUserLoanedBooks();
                    break;
                case "0":
                    userExit = true;
                    saveBookData();
                    saveUserLoanedBooks();
                    break;
                default: System.out.println("Invalid input! Please type number 0-4 only with no space or anything else!");

            }

            System.out.println();
        }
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

    private void loadBookIntoList() {
        bookList = new BookList();
        path = Path.of(book_file);

        if (Files.exists(path)) {
            BookReader.readCSV(book_file, bookList);
        }
        else {
            BookReader.readCSV(book_data, bookList);
        }

    }

    private void viewAllAvailableBooks() {
        for (Book book : bookList.getBookList()) {
            //Only show book that is not loaned by a user
            if (!book.isLoaned()) {
                System.out.println("ID: " + book.getId() + ", " + "Title: " + book.getTitle() + ", " + "Author: " + book.getAuthor() + ", " + "Genre: " + book.getGenre() + ", " + "Gub Genre: " + book.getSubGenre() + ", " + "Publisher: " + book.getPublisher());
            }

        }
        System.out.println("Press enter to finish view");
        scanner.nextLine();
    }

    private void loanBook(int bookId) {
        //Add this book from the bookList to user's loaned book list
        user.addLoanedBook(bookList.getBookListElement(bookId));
        //Mark as true to represent loaned and will not be shown when view available books
        bookList.getBookListElement(bookId).setLoaned(true);
        bookList.getBookListElement(bookId).setLoanedCount(bookList.getBookListElement(bookId).getLoanedCount() + 1);
    }

    private void viewLoanedBooks() {
        //Index represent the id in loaned book
        int index;
        user.getLoanedBooks().getBookList().clear();

        path = Path.of(save_path + user.getUserId() + "_" + user.getUserName() + "_" + save_path_userName);
        if (Files.exists(path)) {
            BookReader.readUserLoanedBooks(save_path + user.getUserId() + "_" + user.getUserName() + "_" + save_path_userName, user.getLoanedBooks());//(save_path + user.getUserId() + "_" + user.getUserName() + "_" + save_path_userName, user.getLoanedBooks());
        } else {
            System.out.println("No loaned books!");
        }

        if (user.getLoanedBooks() != null && !user.getLoanedBooks().getBookList().isEmpty()) {
            index = 0;
            for (Book book : user.getLoanedBooks().getBookList()) {
                index++;
                System.out.println("ID: " + index + ", " + "Title: " + book.getTitle() + ", " + "Author: " + book.getAuthor() + ", " + "Genre: " + book.getGenre() + ", " + "Gub Genre: " + book.getSubGenre() + ", " + "Publisher: " + book.getPublisher());
            }
        }

    }

    private void returnLoanedBook() {
        System.out.println("Please enter the id of loaned book you want to return: ");

        if (user.getLoanedBooks() != null && !user.getLoanedBooks().getBookList().isEmpty()) {
            int index = Integer.parseInt(receiveInput());
            //Set to false first then remove, otherwise unable to set to false after remove from the loaned list
            user.getLoanedBooksElement(index).setLoaned(false);
            user.removeLoanedBook(index);
        } else {
            System.out.println("No loaned book(s). Please loan a book first to return");
        }
    }

    private void saveUserLoanedBooks() {
        BookWriter.writeLoanedBookToCSV(save_path + user.getUserId() + "_" + user.getUserName() + "_" + save_path_userName, user, user.getLoanedBooks().getBookList());
    }

    private void saveBookData() {
        BookWriter.writeBookDataToCSV(book_file, bookList, user);
    }
}
