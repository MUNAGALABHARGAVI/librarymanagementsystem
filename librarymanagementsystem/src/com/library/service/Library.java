package com.library.service;

import com.library.model.Book;
import com.library.model.Member;

public class Library {

    public void issueBook(Book book, Member member) {
        if (!book.isIssued()) {
            book.setIssued(true);
            System.out.println("Book issued to " + member.getName());
        } else {
            System.out.println("Book already issued");
        }
    }

    public void returnBook(Book book, int lateDays) {
        if (book.isIssued()) {
            book.setIssued(false);
            int fine = lateDays * 2;
            System.out.println("Book returned");
            System.out.println("Fine amount: ₹" + fine);
        } else {
            System.out.println("Book was not issued");
        }
    }
}