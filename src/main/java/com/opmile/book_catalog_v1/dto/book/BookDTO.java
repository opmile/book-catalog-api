package com.opmile.book_catalog_v1.dto.book;

import com.opmile.book_catalog_v1.dto.author.AuthorDTO;
import com.opmile.book_catalog_v1.model.Book;

public record BookDTO(
        Long id,
        String title,
        AuthorDTO author,
        int publicationYear
) implements IBookData {
    public BookDTO(Book book) {
        this(
                book.getId(),
                book.getTitle(),
                new AuthorDTO(book.getAuthor()),
                book.getPublicationYear()
        );
    }
}
