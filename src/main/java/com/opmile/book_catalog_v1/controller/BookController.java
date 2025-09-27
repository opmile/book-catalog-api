package com.opmile.book_catalog_v1.controller;

import com.opmile.book_catalog_v1.dto.book.BookCreateDTO;
import com.opmile.book_catalog_v1.dto.book.BookDTO;
import com.opmile.book_catalog_v1.dto.book.BookUpdateDTO;
import com.opmile.book_catalog_v1.model.Book;
import com.opmile.book_catalog_v1.service.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public List<BookDTO> getAllBooks() {
        return bookService.getAllBooks().stream()
                .map(BookDTO::new)
                .toList();
    }

    @GetMapping("/{id}")
    public BookDTO getBookById(@PathVariable Long id) {
        return new BookDTO(bookService.getBookById(id));
    }

    @PostMapping
    public ResponseEntity<BookDTO> createBook(@RequestBody BookCreateDTO dto) {
        Book book = bookService.registerBook(dto);
            return ResponseEntity.status(HttpStatus.CREATED)
                .body(new BookDTO(book));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookDTO> updateBook(@PathVariable Long id,
                                              @RequestBody BookUpdateDTO dto) {
        Book updated = bookService.updateBook(id, dto);
        return ResponseEntity.ok(new BookDTO(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }
}
