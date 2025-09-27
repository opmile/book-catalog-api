package com.opmile.book_catalog_v1.dto.book;

public record BookUpdateDTO(
        String title,
        Long authorId,
        int publicationYear
) implements IBookData {}
