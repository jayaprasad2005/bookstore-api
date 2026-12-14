
package com.bookstore.bookstore_api.controller;

import com.bookstore.bookstore_api.entity.Book;
import com.bookstore.bookstore_api.service.BookService;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // Add a new book
    @PostMapping
    public ResponseEntity<Book> addBook(
            @Valid @RequestBody Book book) {

        Book savedBook = bookService.addBook(book);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedBook);
    }

    // Get all books
    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    // Get book by ID
    @GetMapping("/{id}")
    public Book getBookById(@PathVariable Long id) {
        return bookService.getBookById(id);
    }

    // Update book
    @PutMapping("/{id}")
    public Book updateBook(
            @PathVariable Long id,
            @Valid @RequestBody Book book) {

        return bookService.updateBook(id, book);
    }

    // Delete book
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(
            @PathVariable Long id) {

        bookService.deleteBook(id);

        return ResponseEntity.noContent().build();
    }

    // Search books by title
    @GetMapping("/search")
    public List<Book> searchBooks(
            @RequestParam String title) {

        return bookService.searchBooksByTitle(title);
    }

    // Filter books by author ID
    @GetMapping("/author/{authorId}")
    public List<Book> getBooksByAuthor(
            @PathVariable Long authorId) {

        return bookService.getBooksByAuthor(authorId);
    }

    // Filter books by maximum price
    @GetMapping("/max-price")
    public List<Book> getBooksByMaxPrice(
            @RequestParam Double price) {

        return bookService.getBooksByMaxPrice(price);
    }

    // Filter books by price range
    @GetMapping("/price-range")
    public List<Book> getBooksByPriceRange(
            @RequestParam Double minPrice,
            @RequestParam Double maxPrice) {

        return bookService.getBooksByPriceRange(
                minPrice, maxPrice);
    }

    // Sort books
    @GetMapping("/sort")
    public List<Book> sortBooks(
            @RequestParam(defaultValue = "title") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        return bookService.sortBooks(sortBy, direction);
    }

    // Get books with pagination
    @GetMapping("/page")
    public Page<Book> getBooksWithPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        return bookService.getBooksWithPagination(page, size);
    }
}
