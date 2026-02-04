package com.library.main;

import java.util.Scanner;

import com.library.model.Book;
import com.library.model.Member;
import com.library.service.Library;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Book book = new Book(1, "Java Programming");
        Member member = new Member(101, "bhargavi");
        Library library = new Library();

        int choice;

        do {
            System.out.println("\n----- Library Menu -----");
            System.out.println("1. Issue Book");
            System.out.println("2. Return Book");
            System.out.println("3. Book Status");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    library.issueBook(book, member);
                    break;

                case 2:
                    System.out.print("Enter late days: ");
                    int days = sc.nextInt();
                    library.returnBook(book, days);
                    break;

                case 3:
                    System.out.println("Book Issued: " + book.isIssued());
                    break;

                case 4:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 4);

        sc.close();
    }
}