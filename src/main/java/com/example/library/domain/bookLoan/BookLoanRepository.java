package com.example.library.domain.bookLoan;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookLoanRepository extends JpaRepository<BookLoan, Long> {
    public List<BookLoan> findByUserId(Long userId);
}
