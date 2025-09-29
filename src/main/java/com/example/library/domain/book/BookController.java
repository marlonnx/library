package com.example.library.domain.book;

import com.example.library.domain.book.dto.CreateBookDto;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/books")
public class BookController {
    private final BookService bookService;

    BookController(BookService bookService) {
        this.bookService = bookService;
    }


    @GetMapping()
    public ResponseEntity<List<Book>> getAllBooks() {
        final var list = bookService.getAllBooks();
        return ResponseEntity.ok(list);
    }

    @GetMapping(path = "/{id}")
    public   ResponseEntity<Book> getBook(@PathVariable(name = "id") Long id) {
        final var book = bookService.getBookById(id);
        return ResponseEntity.ok(book);
    }

    @PostMapping(path = "/")
    public  ResponseEntity<Book> createBook(@Valid @RequestBody CreateBookDto dto) {
        final var book = bookService.createBook(dto);
        return ResponseEntity.ok(book);
    }

    @PutMapping(path = "/{id}")
    public  ResponseEntity<Book> updateBook(@PathVariable(name = "id") Long id, @RequestBody Book book) {
        final var updatedBook = bookService.updateBook(id, book);
        return ResponseEntity.ok(updatedBook);
    }


}
