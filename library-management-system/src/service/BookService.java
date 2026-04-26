package service;

import model.Book;
import java.util.*;
import java.util.logging.Logger;


public class BookService {
    private Map<String, Book> books = new HashMap<>();
    private static final Logger logger =
            Logger.getLogger(BookService.class.getName());


    public void addBook(Book book) {
        books.put(book.getIsbn(), book);
        logger.info("Book added: " + book.getTitle());
    }

    public void removeBook(String isbn) {
        books.remove(isbn);
        logger.info("Book removed: " + isbn);
    }

    public void updateBook(String isbn, String newTitle) {
        Book book = books.get(isbn);
        if (book != null) {
            book.setTitle(newTitle);
        }
    }

    public Book searchByIsbn(String isbn) {
        return books.get(isbn);
    }

    public List<Book> search(String keyword) {
        List<Book> result = new ArrayList<>();
        for (Book b : books.values()) {
            if (b.getTitle().toLowerCase().contains(keyword.toLowerCase()) ||
                    b.getAuthor().toLowerCase().contains(keyword.toLowerCase()) ||
                    b.getIsbn().equals(keyword)) {
                result.add(b);
            }
        }
        return result;
    }

    public Collection<Book> getAllBooks() {
        return books.values();
    }

    public List<Book> getAvailableBooks() {
        List<Book> result = new ArrayList<>();
        for (Book b : books.values()) {
            if (b.isAvailable()) result.add(b);
        }
        return result;
    }

    public List<Book> getBorrowedBooks() {
        List<Book> result = new ArrayList<>();
        for (Book b : books.values()) {
            if (!b.isAvailable()) result.add(b);
        }
        return result;
    }
}