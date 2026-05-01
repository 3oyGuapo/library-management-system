package librarymanagement.librarysystem;

import librarymanagement.member.Admin;

import java.util.Scanner;

public class AdminLibrarySystem {
    Scanner scanner;
    Admin admin;
    boolean adminExit;

    public AdminLibrarySystem(Admin admin) {
        this.scanner = new Scanner(System.in);
        this.admin = admin;
        this.adminExit = false;
    }

    public void adminSystemFlow() {

        while (!adminExit) {
            showSystemOptions();
            System.out.println("Please enter your option by typing 0-1.");
            String adminInput = receiveInput();

            switch (adminInput) {
                case "0":
                    adminExit = true;
                    break;
                case "1":
                    //Show all loaned book info
                    break;
            }

        }
    }

    private void showSystemOptions() {
        System.out.println("1. Show loaned book's information");
        System.out.println("0. Exit system");
    }

    private String receiveInput() {
        return scanner.nextLine();
    }
}
