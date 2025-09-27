package com.opmile.book_catalog_v1.dto.book;

public record BookCreateDTO(
        String title,
        Long authorId,
        int publicationYear
) implements IBookData {}
