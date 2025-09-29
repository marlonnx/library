package com.example.library.domain.user.dto;

import com.example.library.domain.user.User;

public record UserDto(Long id, String email, String fullName) {

   public static UserDto fromUser(User user){
       return new UserDto(user.getId(),user.getEmail(),user.getFullName());
   }
}
