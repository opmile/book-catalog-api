package com.opmile.book_catalog_v1.controller;

import com.opmile.book_catalog_v1.dto.author.AuthorCreateDTO;
import com.opmile.book_catalog_v1.dto.author.AuthorDTO;
import com.opmile.book_catalog_v1.dto.author.AuthorUpdateDTO;
import com.opmile.book_catalog_v1.dto.book.BookDTO;
import com.opmile.book_catalog_v1.model.Author;
import com.opmile.book_catalog_v1.service.AuthorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    @GetMapping
    public List<AuthorDTO> getAllAuthors() {
        return authorService.getAllAuthors().stream()
                .map(AuthorDTO::new)
                .toList();
    }

    @GetMapping("/{id}")
    public List<BookDTO> getAuthorById(@PathVariable Long id) {
        return authorService.getAuthorById(id).stream()
                .map(BookDTO::new)
                .toList();
    }

    @PostMapping
    public ResponseEntity<AuthorDTO> createAuthor(@RequestBody AuthorCreateDTO dto) {
        Author author = authorService.registerAuthor(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(new AuthorDTO(author));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AuthorDTO> updateAuthor(@PathVariable Long id,
                                                  @RequestBody AuthorUpdateDTO dto) {
        Author updated = authorService.updateAuthor(id, dto);
        return ResponseEntity.ok(new AuthorDTO(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAuthor(@PathVariable Long id) {
        authorService.deleteAuthor(id);
        return ResponseEntity.noContent().build();
    }
}
