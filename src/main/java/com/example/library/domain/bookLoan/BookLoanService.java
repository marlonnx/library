package com.example.library.domain.bookLoan;

import com.example.library.domain.book.BookRepository;
import com.example.library.domain.user.User;
import com.example.library.exception.ApiException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookLoanService {
    final BookLoanRepository repository;
    final BookRepository bookRepository;

    BookLoanService(BookLoanRepository repository, BookRepository bookRepository) {
        this.repository = repository;
        this.bookRepository = bookRepository;
    }


    public BookLoan createLoan(User user, Long bookId) {
        final var book = bookRepository.findById(bookId)
                .orElseThrow(() -> new EntityNotFoundException(("Book not found")));
        if (book.getQuantity() > 1) {
            final var loan = repository.save(
                    BookLoan.builder()
                            .book(book)
                            .user(user)
                            .build()
            );
            book.setQuantity(book.getQuantity() - 1);
            bookRepository.save(book);
            return loan;
        }
        throw new ApiException("This book no longer has any units available for loan.");
    }

    public BookLoan updateLoan(Long id, BookLoan loan) throws EntityNotFoundException {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("Loan not found");
        }
        return repository.save(loan);
    }

    public BookLoan getLoanById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Loan no found"));
    }


    public List<BookLoan> getUserLoans(User user) {
        return repository.findByUserId(user.getId());
    }

    public void deleteLoan(Long id) {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("Loan not found");
        }
        repository.deleteById(id);
    }
}
