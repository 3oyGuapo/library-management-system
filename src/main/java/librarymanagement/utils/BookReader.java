package librarymanagement.utils;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;
import librarymanagement.library.Book;
import librarymanagement.library.BookList;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;


public class BookReader {
    private static Scanner scanner = new Scanner(System.in);



    public static void readCSV(String file, BookList bookList) {
        try (CSVReader csvReader = new CSVReader(new FileReader(file))) {
            String[] nextLine = csvReader.readNext();

            while ((nextLine = csvReader.readNext()) != null) {
                Book book = new Book(Integer.parseInt(nextLine[0]), nextLine[1], nextLine[2], nextLine[3], nextLine[4], nextLine[5]);

                if (nextLine.length > 6) {
                    book.setLoaned(Boolean.parseBoolean(nextLine[6]));
                    book.setLoanedCount(Integer.parseInt(nextLine[7]));
                }

                bookList.setBookList(book);
            }

        } catch (IOException e) {
            e.printStackTrace();
        } catch (CsvValidationException e) {
            e.printStackTrace();
        }
    }

    public static void readUserLoanedBooks(String file, BookList bookList) {
        try (CSVReader csvReader = new CSVReader(new FileReader(file))) {
            String[] nextLine = csvReader.readNext();

            while ((nextLine = csvReader.readNext()) != null) {
                Book book = new Book(Integer.parseInt(nextLine[1]), nextLine[2], nextLine[3], nextLine[4], nextLine[5], nextLine[6]);

                bookList.setBookList(book);
            }

        } catch (IOException e) {
            e.printStackTrace();
        } catch (CsvValidationException e) {
            e.printStackTrace();
        }
    }
}
