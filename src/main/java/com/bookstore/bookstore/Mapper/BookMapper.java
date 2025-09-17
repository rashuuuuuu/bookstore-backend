package com.bookstore.bookstore.Mapper;
import com.bookstore.bookstore.constants.StatusConstants;
import com.bookstore.bookstore.entity.Book;
import com.bookstore.bookstore.exception.ResourceAlreadyExistsException;
import com.bookstore.bookstore.exception.ResourceNotFoundException;
import com.bookstore.bookstore.model.BookCodeRequest;
import com.bookstore.bookstore.model.BookRequest;
import com.bookstore.bookstore.model.BookResponse;
import com.bookstore.bookstore.model.BookUpdateRequest;
import com.bookstore.bookstore.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookMapper {
    private final BookRepository bookRepository;
    /**
     * this is book mapper to provide only required data to user
     */
    @Autowired
    private final ModelMapper modelMapper;

    public Book saveBookDetails(BookRequest bookRequest) {
        if (bookRepository.existsByBookCode(bookRequest.getBookCode())) {
            throw new ResourceAlreadyExistsException(bookRequest.getBookCode());
        }else{
            Book book = new  Book();
            book.setBookCode(bookRequest.getBookCode());
            book.setName(bookRequest.getName());
            book.setAuthor(bookRequest.getAuthor());
            book.setCategory(bookRequest.getCategory());
            book.setDescription(bookRequest.getDescription());
            book.setIcon(bookRequest.getIcon());
            book.setPublisher(bookRequest.getPublisher());
            book.setPrice(bookRequest.getPrice());
            book.setStatus(StatusConstants.CRETAED.getName());
            return bookRepository.save(book);
        }

    }

    public Book updateBookDetails(BookUpdateRequest bookUpdateRequest) {
        Optional<Book> optionalBook = bookRepository.findByBookCode(bookUpdateRequest.getBookCode());
        if (optionalBook.isPresent()) {
            Book book = optionalBook.get();
            book.setBookCode(bookUpdateRequest.getBookCode());
            book.setAuthor(bookUpdateRequest.getAuthor());
            book.setPublisher(bookUpdateRequest.getPublisher());
            book.setCategory(bookUpdateRequest.getCategory());
            book.setDescription(bookUpdateRequest.getDescription());
            book.setIcon(bookUpdateRequest.getIcon());
            book.setStatus(StatusConstants.EDITED.getName());
            return bookRepository.save(book);
        } else {
            throw new ResourceNotFoundException(bookUpdateRequest.getBookCode());
        }

    }

    public void deleteBookDetails(BookCodeRequest bookCodeRequest) {
        Optional<Book> book = bookRepository.getByBookCode(bookCodeRequest.getBookCode());
        if (book.isPresent()) {
            Book foundBook = book.get();
            foundBook.setStatus(StatusConstants.DELETED.getName());
            bookRepository.save(foundBook);
        } else {
            throw new ResourceNotFoundException(bookCodeRequest.getBookCode());
        }
    }

    public List<BookResponse> findAllBooks() {
        List<Book> books = bookRepository.findAll();
        return books.stream().map((book) -> modelMapper.map(book, BookResponse.class)).collect(Collectors.toList());
    }

    public List<BookResponse> findAllBooksByCategory(String category) {
        List<Book>books=bookRepository.findByCategory(category);
        return books.stream().map((book) -> modelMapper.map(book, BookResponse.class)).collect(Collectors.toList());
    }

public List<BookResponse> findByBookCode(BookCodeRequest bookCodeRequest) {
       Optional<Book>books=bookRepository.findByBookCode(bookCodeRequest.getBookCode());
        return  books.stream().map((book) -> modelMapper.map(book, BookResponse.class)).collect(Collectors.toList());
    }

}

