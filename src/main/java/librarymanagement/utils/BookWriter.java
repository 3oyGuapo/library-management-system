package librarymanagement.utils;

import com.opencsv.CSVWriter;
import librarymanagement.library.Book;
import librarymanagement.library.BookList;
import librarymanagement.member.Account;
import librarymanagement.member.User;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class BookWriter {


    public static void writeLoanedBookToCSV(String filepath, User user, ArrayList<Book> loanedList) {
        try {
            File file = new File(filepath);
            FileWriter fileWriter = new FileWriter(file);
            FileWriter fileWriter2 = new FileWriter(file, true);

            CSVWriter writer = new CSVWriter(fileWriter);

            String[] header = {"Loaner", "Book Id", "Title", "Author", "Genre", "SubGenre", "Publisher"};
            writer.writeNext(header);


            for (Book book: loanedList) {
                String[] line = {user.getUserName(), Integer.toString(book.getId()), book.getTitle(), book.getAuthor(), book.getGenre(), book.getSubGenre(), book.getPublisher()};
                writer.writeNext(line);
            }
            writer.close();
        }
        catch (IOException e) {
            e.printStackTrace();
        }

    }

    public static void writeBookDataToCSV(String filepath, BookList bookList, Account account) {
        try {
            File file = new File(filepath);
            FileWriter fileWriter = new FileWriter(file);

            CSVWriter writer = new CSVWriter(fileWriter);

            //Might need to show loaner in the future
            String[] header = {"Book Id", "Title", "Author", "Genre", "SubGenre", "Publisher", "Loaned", "Loaned Count"};
            writer.writeNext(header);

            for (Book book: bookList.getBookList()) {
                String[] line = {Integer.toString(book.getId()), book.getTitle(), book.getAuthor(), book.getGenre(), book.getSubGenre(), book.getPublisher(), Boolean.toString(book.isLoaned()), Integer.toString(book.getLoanedCount())};
                writer.writeNext(line);
            }
            writer.close();
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }

}
