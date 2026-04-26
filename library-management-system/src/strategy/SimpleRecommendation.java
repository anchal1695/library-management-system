package strategy;

import model.*;
import java.util.*;
import java.util.stream.Collectors;

public class SimpleRecommendation implements RecommendationStrategy {

    private List<Book> allBooks;

    public SimpleRecommendation(List<Book> books) {
        this.allBooks = books;
    }

    public List<Book> recommend(Patron patron) {

        Set<String> authors = patron.getLoanHistory()
                .stream()
                .map(l -> l.getBook().getAuthor())
                .collect(Collectors.toSet());

        List<Book> result = new ArrayList<>();

        for (Book b : allBooks) {
            boolean alreadyBorrowed = patron.getLoanHistory()
                    .stream()
                    .anyMatch(l -> l.getBook().equals(b));

            if (authors.contains(b.getAuthor()) && !alreadyBorrowed) {
                result.add(b);
            }
        }
        return result;
    }
}