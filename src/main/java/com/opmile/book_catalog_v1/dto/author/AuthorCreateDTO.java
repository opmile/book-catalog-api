package com.opmile.book_catalog_v1.dto.author;

public record AuthorCreateDTO(
        String name
) implements IAuthorData {
}
