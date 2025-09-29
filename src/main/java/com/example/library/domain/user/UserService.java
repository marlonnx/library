package com.example.library.domain.user;

import com.example.library.domain.user.dto.RegisterUserDto;
import com.example.library.domain.user.dto.UserDto;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserService implements UserDetailsService {
    private final UserRepository userRepository;

    UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

//    public UserDto create(RegisterUserDto userDto) {
//        final var user = userRepository.save(User.builder().email(userDto.email()).password(userDto.password()).fullName(userDto.fullName()).build());
//        return UserDto.fromUser(user);
//    }

    public UserDto getUserById(Long id) {
        final var user = userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("User not found"));

        return UserDto.fromUser(user);
    }

    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));
    }

    @Override
    public UserDetails loadUserByUsername(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + email));
    }


}
