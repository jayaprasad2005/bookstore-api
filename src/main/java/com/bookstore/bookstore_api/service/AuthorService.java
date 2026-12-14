
package com.bookstore.bookstore_api.service;

import com.bookstore.bookstore_api.entity.Author;
import com.bookstore.bookstore_api.repository.AuthorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    // Add author
    public Author addAuthor(Author author) {
        return authorRepository.save(author);
    }

    // Get all authors
    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }

    // Get author by ID
    
public Author getAuthorById(Long id) {
    return authorRepository.findById(id)
            .orElseThrow(() ->
                new org.springframework.web.server.ResponseStatusException(
                    org.springframework.http.HttpStatus.NOT_FOUND,
                    "Author not found with ID: " + id
                ));
            }


    // Update author
    public Author updateAuthor(Long id, Author updatedAuthor) {
        Author author = getAuthorById(id);

        author.setName(updatedAuthor.getName());
        author.setEmail(updatedAuthor.getEmail());

        return authorRepository.save(author);
    }

    // Delete author
    public void deleteAuthor(Long id) {
        Author author = getAuthorById(id);
        authorRepository.delete(author);
    }
}
