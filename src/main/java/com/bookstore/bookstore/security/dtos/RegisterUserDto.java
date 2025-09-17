package com.bookstore.bookstore.security.dtos;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class RegisterUserDto {
    private String email;

    private String password;

    private String fullName;
}