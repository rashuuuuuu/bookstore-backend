package com.bookstore.bookstore.Aspect;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = UniqueBookCodeValidation.class)
@Target({ ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
public @interface UniqueBookCode {
    String message() default "Book code already exists";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}