
package com.bookstore.bookstore_api.service;
import org.springframework.data.domain.Sort;
import com.bookstore.bookstore_api.entity.Book;
import com.bookstore.bookstore_api.entity.Author;
import com.bookstore.bookstore_api.repository.BookRepository;
import com.bookstore.bookstore_api.repository.AuthorRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public BookService(BookRepository bookRepository,
                       AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    // Add a new book
    public Book addBook(Book book) {
        Long authorId = book.getAuthor().getId();

        Author author = authorRepository.findById(authorId)
                .orElseThrow(() ->
                    new RuntimeException("Author not found"));

        book.setAuthor(author);
        return bookRepository.save(book);
    }

    // Get all books
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // Get book by ID
    
public Book getBookById(Long id) {
    return bookRepository.findById(id)
            .orElseThrow(() ->
                new org.springframework.web.server.ResponseStatusException(
                    org.springframework.http.HttpStatus.NOT_FOUND,
                    "Book not found with ID: " + id
                ));
    }


    // Update book
    public Book updateBook(Long id, Book updatedBook) {
        Book book = getBookById(id);

        book.setTitle(updatedBook.getTitle());
        book.setIsbn(updatedBook.getIsbn());
        book.setPrice(updatedBook.getPrice());
        book.setPublishedYear(updatedBook.getPublishedYear());

        if (updatedBook.getAuthor() != null) {
            Long authorId = updatedBook.getAuthor().getId();

            Author author = authorRepository.findById(authorId)
                    .orElseThrow(() ->
                        new RuntimeException("Author not found"));

            book.setAuthor(author);
        }

        return bookRepository.save(book);
    }

    // Delete book
    public void deleteBook(Long id) {
        Book book = getBookById(id);
        bookRepository.delete(book);
    }
    public List<Book> searchBooksByTitle(String title) {
        return bookRepository.findByTitleContainingIgnoreCase(title);
    }

    // Filter books by author ID
    public List<Book> getBooksByAuthor(Long authorId) {
        return bookRepository.findByAuthor_Id(authorId);
    }

    // Filter books by maximum price
    public List<Book> getBooksByMaxPrice(Double price) {
        return bookRepository.findByPriceLessThanEqual(price);
    }

    // Filter books by price range
    public List<Book> getBooksByPriceRange(
            Double minPrice, Double maxPrice) {
        return bookRepository.findByPriceBetween(minPrice, maxPrice);
    }
    // Sort books
    public List<Book> sortBooks(String sortBy, String direction) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        return bookRepository.findAll(sort);
    }
    // Get books with pagination
    public Page<Book> getBooksWithPagination(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        return bookRepository.findAll(pageable);
    }

}
