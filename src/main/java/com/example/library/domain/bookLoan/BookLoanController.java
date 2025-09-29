package com.example.library.domain.bookLoan;

import com.example.library.domain.bookLoan.dto.CreateBookLoanDto;
import com.example.library.domain.user.User;
import com.example.library.domain.user.UserRepository;
import com.example.library.domain.user.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/book-loans")
public class BookLoanController {
    private UserService userService;
    private BookLoanService bookLoanService;


    BookLoanController(BookLoanService bookLoanService, UserService userService) {
        this.bookLoanService = bookLoanService;
        this.userService = userService;
    }

    @PostMapping()
    public ResponseEntity<BookLoan> createLoan(@RequestBody CreateBookLoanDto body, @AuthenticationPrincipal User user) {
        final var loan = bookLoanService.createLoan(user, body.bookId());
        return ResponseEntity.ok(loan);
    }

    @GetMapping
    public ResponseEntity<List<BookLoan>> getLoans(@AuthenticationPrincipal User user){
        final var list = bookLoanService.getUserLoans(user);
        return ResponseEntity.ok(list);
    }
}
