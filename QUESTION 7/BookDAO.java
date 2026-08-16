package model;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {

    public List<Book> getAllBooks() {

        List<Book> books = new ArrayList<>();

        books.add(
                new Book(
                        1,
                        "Java Programming",
                        "James Gosling"
                )
        );

        books.add(
                new Book(
                        2,
                        "Advanced Programming",
                        "John Smith"
                )
        );

        books.add(
                new Book(
                        3,
                        "Database Systems",
                        "Thomas Connolly"
                )
        );

        return books;
    }
}