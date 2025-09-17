package com.bookstore.bookstore.service;

import com.bookstore.bookstore.model.BookCodeRequest;
import com.bookstore.bookstore.model.BookRequest;
import com.bookstore.bookstore.model.BookUpdateRequest;
import com.bookstore.bookstore.model.ServerResponse;
import org.springframework.data.domain.Pageable;


public interface BookService {
    ServerResponse createBook(BookRequest bookRequest);
    ServerResponse updateBook(BookUpdateRequest bookUpdateRequest);
    ServerResponse deleteBook(BookCodeRequest bookCodeRequest);
    ServerResponse getBookByCode(BookCodeRequest bookCodeRequest);
    ServerResponse getAllBooks(Pageable pageable);
    ServerResponse findAllBooksByCategory(String category);
}
