package librarymanagement.librarysystem;

import librarymanagement.library.Book;
import librarymanagement.library.BookList;
import librarymanagement.member.Admin;
import librarymanagement.utils.BookReader;
import librarymanagement.utils.BookWriter;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class AdminLibrarySystem {
    Scanner scanner;
    Admin admin;
    boolean adminExit;
    BookList bookList;
    private String book_data = "books_data.csv";
    private String book_file = "data/books_data_status.csv";
    Path path;

    public AdminLibrarySystem(Admin admin) {
        loadBook();
        this.scanner = new Scanner(System.in);
        this.admin = admin;
        this.adminExit = false;
    }

    public void adminSystemFlow() {

        while (!adminExit) {
            showSystemOptions();
            System.out.println("Please enter your option by typing 0-2.");
            String adminInput = receiveInput();

            switch (adminInput) {
                case "0":
                    adminExit = true;
                    break;
                case "1":
                    reportAllLoanedBooks();
                    break;
                case "2":
                    saveBookData();
                    break;
                default: System.out.println("Invalid input! Please type number 0-4 only with no space or anything else!");
            }

        }
    }

    private void showSystemOptions() {
        System.out.println("1. Show loaned book's information");
        System.out.println("2. Save book data");
        System.out.println("0. Exit system");
    }

    private String receiveInput() {
        return scanner.nextLine();
    }

    private void loadBook() {
        bookList = new BookList();
        path = Path.of(book_file);

        if (Files.exists(path)) {
            BookReader.readCSV(book_file, bookList);
        }
        else {
            BookReader.readCSV(book_data, bookList);
        }
    }

    private void reportAllLoanedBooks() {
        for (Book book: bookList.getBookList()) {
            if (book.isLoaned()) {
                System.out.println("ID: " + book.getId() + ", " + "Title: " + book.getTitle() + ", " + "Author: " + book.getAuthor() + ", " + "Genre: " + book.getGenre() + ", " + "Gub Genre: " + book.getSubGenre() + ", " + "Publisher: " + book.getPublisher() + ", " + "Loaned Count: " + book.getLoanedCount());
            }
        }
        System.out.println("Press enter to finish view");
        scanner.nextLine();
    }

    private void saveBookData() {
        BookWriter.writeBookDataToCSV(book_file, bookList, admin);
    }
}
