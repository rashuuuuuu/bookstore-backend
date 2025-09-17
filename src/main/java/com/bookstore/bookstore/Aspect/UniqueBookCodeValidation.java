package com.bookstore.bookstore.Aspect;

import com.bookstore.bookstore.repository.BookRepository;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class UniqueBookCodeValidation implements ConstraintValidator<UniqueBookCode, String> {
    @Autowired
    private BookRepository bookRepository;

    @Override
    public boolean isValid(String bookCode, ConstraintValidatorContext context) {
        if (bookCode == null) return true; // handle @NotNull separately if needed
        return !bookRepository.existsByBookCode(bookCode);
    }
}
