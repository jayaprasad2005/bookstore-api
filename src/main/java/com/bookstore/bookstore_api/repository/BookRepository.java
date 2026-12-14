
package com.bookstore.bookstore_api.repository;

import com.bookstore.bookstore_api.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {

    // Search by title
    List<Book> findByTitleContainingIgnoreCase(String title);

    // Filter by author ID
    List<Book> findByAuthor_Id(Long authorId);

    // Filter by maximum price
    List<Book> findByPriceLessThanEqual(Double price);

    // Filter by price range
    List<Book> findByPriceBetween(Double minPrice, Double maxPrice);
}
