package com.bookstore.bookstore.exception.handler;
import com.bookstore.bookstore.exception.ResourceAlreadyExistsException;
import com.bookstore.bookstore.exception.ResourceNotFoundException;
import com.bookstore.bookstore.model.ServerResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
@ControllerAdvice
public class BookRestExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    protected ResponseEntity<Object> handleResourceNotFoundException(ResourceNotFoundException ex) {
        HttpStatus status = HttpStatus.NOT_FOUND;
        ServerResponse<String> response = ServerResponse.<String>builder()
                .httpStatus(HttpStatus.OK)
                .success(true)
                .message("Resource not found")
                .data(""+ex.getMessage())
//                .timestamp(LocalDateTime.now())
                .statusCode("200")
                .build();
        return new ResponseEntity<>(response, status);
    }

    @ExceptionHandler(ResourceAlreadyExistsException.class)
    public ResponseEntity<Object> handleResourceAlreadyExistsException
            (ResourceAlreadyExistsException alreadyExists) {
        HttpStatus status = HttpStatus.ALREADY_REPORTED;
        ServerResponse<String> response = ServerResponse.<String>builder()
                .httpStatus(HttpStatus.OK)
                .success(true)
                .message("Resource already exists")
                .data(""+alreadyExists.getMessage())
//                .timestamp(LocalDateTime.now())
                .statusCode("200")
                .build();
        return new ResponseEntity<>(response, status);
    }


}

