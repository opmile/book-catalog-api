package com.opmile.book_catalog_v1.service;

import com.opmile.book_catalog_v1.dto.author.AuthorCreateDTO;
import com.opmile.book_catalog_v1.dto.author.AuthorUpdateDTO;
import com.opmile.book_catalog_v1.exceptions.AuthorNotFoundException;
import com.opmile.book_catalog_v1.exceptions.DuplicateAuthorException;
import com.opmile.book_catalog_v1.model.Author;
import com.opmile.book_catalog_v1.model.Book;
import com.opmile.book_catalog_v1.repository.AuthorRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }

    public List<Book> getAuthorById(Long id) {
        return authorRepository.findByAuthorId(id)
                .orElseThrow(() -> new AuthorNotFoundException("Autor não encontrado!"));
    }

    @Transactional
    public Author registerAuthor(AuthorCreateDTO dto) {
        if (authorRepository.existsByName(dto.name())) {
            throw new DuplicateAuthorException("Autor já existe na base de dados");
        }

        return authorRepository.save(new Author(dto.name()));
    }

    @Transactional
    public Author updateAuthor(Long id, AuthorUpdateDTO dto) {
        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new AuthorNotFoundException("Autor não encontrado!"));

        author.setName(dto.name());

        return authorRepository.save(author);
    }

    @Transactional
    public void deleteAuthor(Long id) {
        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new AuthorNotFoundException("Autor não encontrado!"));

        authorRepository.delete(author);
    }
}
