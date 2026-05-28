package app.product.ex01.service;

import app.product.ex01.model.Book;
import app.product.ex01.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }

    public Book createBook(Book book) {
        if (book.getTitle() == null || book.getTitle().isEmpty() ||
            book.getAuthor() == null || book.getAuthor().isEmpty() ||
            book.getPrice() == null || book.getPrice() < 0) {
            throw new IllegalArgumentException("Invalid book data");
        }
        return bookRepository.save(book);
    }

    public Optional<Book> updateBook(Long id, Book bookDetails) {
        Optional<Book> book = bookRepository.findById(id);
        if (book.isPresent()) {
            Book existingBook = book.get();
            if (bookDetails.getTitle() != null && !bookDetails.getTitle().isEmpty()) {
                existingBook.setTitle(bookDetails.getTitle());
            }
            if (bookDetails.getAuthor() != null && !bookDetails.getAuthor().isEmpty()) {
                existingBook.setAuthor(bookDetails.getAuthor());
            }
            if (bookDetails.getPrice() != null && bookDetails.getPrice() >= 0) {
                existingBook.setPrice(bookDetails.getPrice());
            }
            return Optional.of(bookRepository.save(existingBook));
        }
        return Optional.empty();
    }

    public boolean deleteBook(Long id) {
        if (bookRepository.existsById(id)) {
            return bookRepository.deleteById(id);
        }
        return false;
    }
}

