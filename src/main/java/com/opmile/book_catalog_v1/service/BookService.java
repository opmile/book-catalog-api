package com.opmile.book_catalog_v1.service;

import com.opmile.book_catalog_v1.dto.book.BookCreateDTO;
import com.opmile.book_catalog_v1.dto.book.BookUpdateDTO;
import com.opmile.book_catalog_v1.exceptions.AuthorNotFoundException;
import com.opmile.book_catalog_v1.exceptions.BookNotFoundException;
import com.opmile.book_catalog_v1.model.Author;
import com.opmile.book_catalog_v1.model.Book;
import com.opmile.book_catalog_v1.repository.AuthorRepository;
import com.opmile.book_catalog_v1.repository.BookRepository;
import com.opmile.book_catalog_v1.service.validate.BookValidationStrategy;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final List<BookValidationStrategy> bookValidators;


    public BookService(BookRepository bookRepository, AuthorRepository authorRepository, BookValidationStrategy bookValidator, List<BookValidationStrategy> bookValidators) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
        this.bookValidators = bookValidators;
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Livro não encontrado!"));
    }

    @Transactional
    public Book registerBook(BookCreateDTO dto) {
        Author author = authorRepository.findById(dto.authorId())
                .orElseThrow(() -> new AuthorNotFoundException("Autor não encontrado!"));

        bookValidators.forEach(v -> v.validate(dto));

        return bookRepository.save(new Book(dto.title(), author, dto.publicationYear()));
    }

    @Transactional
    public Book updateBook(Long id, BookUpdateDTO dto) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Livro não encontrado!"));

        bookValidators.forEach(v -> v.validate(dto));

        book.setTitle(dto.title());
        book.setAuthor(authorRepository.getReferenceById(dto.authorId()));
        book.setPublicationYear(dto.publicationYear());

        return bookRepository.save(book);
    }

    @Transactional
    public void deleteBook(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Livro não encontrado!"));

        bookRepository.delete(book);
    }
}
