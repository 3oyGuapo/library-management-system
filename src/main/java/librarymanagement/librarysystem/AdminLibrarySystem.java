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

    }
}
