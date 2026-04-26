package main;

import model.*;
import service.*;
import observer.*;
import strategy.*;

import java.util.*;

public class LibraryApp {
    public static void main(String[] args) {

        BookService bookService = new BookService();
        PatronService patronService = new PatronService();
        LendingService lendingService = new LendingService();

        Book b1 = new Book("Java Basics", "James", "111", 2020);
        Book b2 = new Book("Advanced Java", "James", "222", 2022);

        bookService.addBook(b1);
        bookService.addBook(b2);

        Patron p1 = new Patron("1", "Anchal");
        patronService.addPatron(p1);

        Loan loan = lendingService.checkout(b1, p1);

        // Reservation
        NotificationService observer = new NotificationService("User2");
        lendingService.reserveBook(b1, observer);

        // Return (triggers notification)
        lendingService.returnBook(loan);

        // Recommendation
        RecommendationStrategy strategy =
                new SimpleRecommendation(new ArrayList<>(bookService.getAllBooks()));

        System.out.println("Recommended:");
        for (Book b : strategy.recommend(p1)) {
            System.out.println(b.getTitle());
        }
    }
}