package mate.academy;

import java.math.BigDecimal;
import java.util.Optional;
import mate.academy.dao.BookDao;
import mate.academy.lib.Injector;
import mate.academy.model.Book;

public class Main {
    private static final Injector injector =
            Injector.getInstance("mate.academy");

    public static void main(String[] args) {
        BookDao bookDao = (BookDao) injector.getInstance(BookDao.class);

        Book book = new Book("Clean Code", new BigDecimal("29.99"));
        bookDao.create(book);
        System.out.println("Created: " + book);

        Optional<Book> foundBook = bookDao.findById(book.getId());
        System.out.println("Found: " + foundBook);

        System.out.println("All books: " + bookDao.findAll());

        book.setTitle("Clean Code: Updated Edition");
        book.setPrice(new BigDecimal("34.99"));
        bookDao.update(book);
        System.out.println("Updated: " + bookDao.findById(book.getId()));

        boolean deleted = bookDao.deleteById(book.getId());
        System.out.println("Deleted: " + deleted);

        System.out.println("After deletion: " + bookDao.findById(book.getId()));
    }
}
