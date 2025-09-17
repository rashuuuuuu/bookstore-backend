package com.bookstore.bookstore.controller;
import com.bookstore.bookstore.aop.AspectConfiguration;
import com.bookstore.bookstore.constants.ApiConstants;
import com.bookstore.bookstore.model.BookCodeRequest;
import com.bookstore.bookstore.model.BookRequest;
import com.bookstore.bookstore.model.BookUpdateRequest;
import com.bookstore.bookstore.model.ServerResponse;
import com.bookstore.bookstore.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import static com.bookstore.bookstore.constants.ApiConstants.*;

@RestController
@RequestMapping(ApiConstants.BOOK)
@RequiredArgsConstructor
public class BookController {
    private final BookService bookService;

    @AspectConfiguration
    @PostMapping(CREATE)
    public ServerResponse<?> createBank(@Valid @RequestBody BookRequest bookRequest) {
        return bookService.createBook(bookRequest);
    }

    @PostMapping(UPDATE)
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ServerResponse<?> updateBank(@Valid @RequestBody BookUpdateRequest bookUpdateRequest) {
        return bookService.updateBook(bookUpdateRequest);
    }

    @PostMapping(DELETE)
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ServerResponse<?> deleteBank(@Valid @RequestBody BookCodeRequest bookCodeRequest) {
        return bookService.deleteBook(bookCodeRequest);

    }

    @AspectConfiguration
    @GetMapping(GET + ALL)
    @PreAuthorize("hasAnyRole('ROLE_ADMIN')")
    public ServerResponse getAllBooks(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "establishedDate") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir
    ) {
        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return bookService.getAllBooks(pageable);
    }

    @GetMapping(GET+CODE)
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ServerResponse getBookCode(@Valid @RequestBody BookCodeRequest bookCodeRequest) {
        return  bookService.getBookByCode(bookCodeRequest);
    }

}