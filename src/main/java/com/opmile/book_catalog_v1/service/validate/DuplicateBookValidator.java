package com.opmile.book_catalog_v1.service.validate;

import com.opmile.book_catalog_v1.dto.book.BookCreateDTO;
import com.opmile.book_catalog_v1.dto.book.BookUpdateDTO;
import com.opmile.book_catalog_v1.dto.book.IBookData;
import com.opmile.book_catalog_v1.exceptions.DuplicateBookException;
import com.opmile.book_catalog_v1.repository.BookRepository;
import org.springframework.stereotype.Component;

@Component
public class DuplicateBookValidator implements BookValidationStrategy {

    private final BookRepository bookRepository;

    public DuplicateBookValidator(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public void validate(IBookData dto) {
        if (dto instanceof BookCreateDTO createDTO) {
            // validação de criação
            if (bookRepository.existsByTitleAndAuthorId(createDTO.title(), createDTO.authorId())) {
                throw new DuplicateBookException("Livro já existe na base de dados!");
            }
        } else if (dto instanceof BookUpdateDTO updateDTO) {
            // validação de update
            if (!bookRepository.existsByTitle(updateDTO.title())) {
                throw new DuplicateBookException("Livro não existe na base de dados!");
            }
        }
    }
}
