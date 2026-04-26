package service;

import model.*;
import observer.Observer;
import java.util.logging.Logger;

public class LendingService {


    private static final Logger logger =
            Logger.getLogger(LendingService.class.getName());

    public Loan checkout(Book book, Patron patron) {
        if (!book.isAvailable()) {
            logger.warning("Book not available: " + book.getTitle());
            throw new RuntimeException("Book not available");
        }

        book.setAvailable(false);

        Loan loan = new Loan(book, patron);
        patron.addLoan(loan);

        logger.info("Book issued: " + book.getTitle() + " to " + patron.getName());

        return loan;
    }
    public void returnBook(Loan loan) {
        loan.closeLoan();
        Book book = loan.getBook();

        book.setAvailable(true);

        logger.info("Book returned: " + book.getTitle());

        book.notifyNext();
    }

    public void reserveBook(Book book, Observer observer) {
        if (book.isAvailable()) {
            observer.update("Book is already available: " + book.getTitle());
        } else {
            book.addReservation(observer);
            System.out.println("Reservation added for " + book.getTitle());
        }
    }

}