
package com.bookstore.bookstore_api.controller;

import com.bookstore.bookstore_api.entity.Author;
import com.bookstore.bookstore_api.service.AuthorService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

@RestController
@RequestMapping("/api/authors")
public class AuthorController {

    private final AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    // Add a new author
    @PostMapping
    public ResponseEntity<Author> addAuthor(
            @Valid @RequestBody Author author) {

        Author savedAuthor = authorService.addAuthor(author);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedAuthor);
    }

    // Get all authors
    @GetMapping
    public List<Author> getAllAuthors() {
        return authorService.getAllAuthors();
    }

    // Get author by ID
    @GetMapping("/{id}")
    public Author getAuthorById(@PathVariable Long id) {
        return authorService.getAuthorById(id);
    }

    // Update author
    @PutMapping("/{id}")
    public Author updateAuthor(
            @PathVariable Long id,
            @Valid @RequestBody Author author) {

        return authorService.updateAuthor(id, author);
    }

    // Delete author
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAuthor(
            @PathVariable Long id) {

        authorService.deleteAuthor(id);

        return ResponseEntity.noContent().build();
    }
}
