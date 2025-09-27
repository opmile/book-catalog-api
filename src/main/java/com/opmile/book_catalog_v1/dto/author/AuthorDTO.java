package com.opmile.book_catalog_v1.dto.author;

import com.opmile.book_catalog_v1.model.Author;

public record AuthorDTO(
        Long id,
        String name
) {
    public AuthorDTO(Author author) {
        this(
                author.getId(),
                author.getName()
        );
    }
}
