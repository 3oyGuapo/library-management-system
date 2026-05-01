package librarymanagement;

import librarymanagement.library.Book;
import librarymanagement.library.BookList;
import librarymanagement.librarysystem.AdminLibrarySystem;
import librarymanagement.librarysystem.LibrarySystem;
import librarymanagement.member.Admin;
import librarymanagement.member.User;
import librarymanagement.utils.BookReader;
import java.util.Scanner;

public class App
{
    public static void main( String[] args ) {
        //Todo: Register function
        User user1 = new User(1, "Sam", "example@nology.com", "123");
        Admin admin1 = new Admin(1, "Admin 1", "admin@nology.com", "admin123");
        Scanner scanner = new Scanner(System.in);

        //Todo: Login class or method
        while (true) {
            System.out.println("Please select login option:");
            System.out.println("1. Login as user");
            System.out.println("2. Login as admin");
            System.out.println("0. Exit");
            String option = scanner.nextLine();

            if (option.equals("1")) {
                LibrarySystem libSystem = new LibrarySystem(user1);
                libSystem.systemFlow();
            } else if (option.equals("2")) {
                AdminLibrarySystem adminLibSystem = new AdminLibrarySystem(admin1);
                adminLibSystem.adminSystemFlow();
            } else if (option.equals("0")) {
                break;
            } else {
                System.out.println("Invalid input! Please follow the instruction.");
                System.out.println();
            }
        }


    }
}
