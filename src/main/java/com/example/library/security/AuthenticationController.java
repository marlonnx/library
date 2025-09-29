package com.example.library.security;

import com.example.library.domain.user.User;
import com.example.library.domain.user.dto.RegisterUserDto;
import com.example.library.domain.user.dto.UserDto;
import com.example.library.security.dto.AuthenticationRequest;
import com.example.library.security.dto.AuthenticationResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthenticationController {
    private final JwtService jwtService;
    private final AuthenticationService authService;

    AuthenticationController(JwtService jwtService, AuthenticationService authService) {
        this.authService = authService;
        this.jwtService = jwtService;
    }

    @PostMapping("/signup")
    public ResponseEntity<UserDto> register(@Valid @RequestBody RegisterUserDto registerUserDto) {
        var registeredUser = this.authService.signup(registerUserDto);

        return ResponseEntity.ok(registeredUser);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthenticationResponse> authenticate(@RequestBody AuthenticationRequest loginUserDto) {
        User authenticatedUser = authService.authenticate(loginUserDto);

        String jwtToken = jwtService.generateToken(authenticatedUser);

        AuthenticationResponse authenticationResponse = new AuthenticationResponse(jwtToken, jwtService.getExpirationTime());

        return ResponseEntity.ok(authenticationResponse);
    }
}
