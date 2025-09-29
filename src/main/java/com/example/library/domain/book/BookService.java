package com.example.library.domain.book;

import com.example.library.domain.book.dto.CreateBookDto;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    private final BookRepository repository;

    BookService(BookRepository repository) {
        this.repository = repository;
    }


    public Book createBook(CreateBookDto dto) {
        return repository.save(Book.builder().title(dto.title()).build());
    }

    public List<Book> getAllBooks() {
        return repository.findAll();
    }

    public Book getBookById(Long id) {
        return repository.findById(id).orElseThrow(() -> new EntityNotFoundException("Book not found"));
    }

    public Book updateBook(Long id, Book book) throws EntityNotFoundException {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("Book not found");
        }
        return repository.save(book);
    }

    public void deleteBook(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
        } else {
            throw new EntityNotFoundException("Book no found");
        }
    }
}
