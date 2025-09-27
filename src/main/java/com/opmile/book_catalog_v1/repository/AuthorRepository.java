package com.opmile.book_catalog_v1.repository;

import com.opmile.book_catalog_v1.model.Author;
import com.opmile.book_catalog_v1.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {

    @Query("SELECT b FROM Book b JOIN b.author a WHERE a.id = :authorId")
    Optional<List<Book>> findByAuthorId(@Param("authorId") Long authorId);

    boolean existsByName(String name);

}
