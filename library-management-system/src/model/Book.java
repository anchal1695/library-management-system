package model;

import observer.Observer;
import java.util.*;

public class Book {
    private String title;
    private String author;
    private String isbn;
    private int year;
    private boolean available = true;

    private Queue<Observer> reservationQueue = new LinkedList<>();

    public Book(String title, String author, String isbn, int year) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.year = year;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getIsbn() { return isbn; }
    public boolean isAvailable() { return available; }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    // Reservation
    public void addReservation(Observer observer) {
        reservationQueue.add(observer);
    }

    public void notifyNext() {
        if (!reservationQueue.isEmpty()) {
            Observer o = reservationQueue.poll();
            o.update("Book available: " + title);
        }
    }
}