package com.opmile.book_catalog_v1.repository;

import com.opmile.book_catalog_v1.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    boolean existsByTitleAndAuthorId(String title, Long id);

    boolean existsByTitle(String title);

}
