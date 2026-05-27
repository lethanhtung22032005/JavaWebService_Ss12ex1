package springboot.ss12ex1.service;

import org.springframework.stereotype.Service;
import springboot.ss12ex1.model.Book;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {

    private final List<Book> books = new ArrayList<>();

    private Long currentId = 1L;

    public List<Book> getAllBooks() {
        return books;
    }

    public Book getBookById(Long id) {

        return books.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public Book createBook(Book book) {

        book.setId(currentId++);

        books.add(book);

        return book;
    }

    public Book updateBook(Long id, Book updatedBook) {

        Book existingBook = getBookById(id);

        if (existingBook == null) {
            return null;
        }

        existingBook.setTitle(updatedBook.getTitle());
        existingBook.setAuthor(updatedBook.getAuthor());
        existingBook.setPrice(updatedBook.getPrice());

        return existingBook;
    }

    public boolean deleteBook(Long id) {

        Book book = getBookById(id);

        if (book == null) {
            return false;
        }

        books.remove(book);

        return true;
    }
}