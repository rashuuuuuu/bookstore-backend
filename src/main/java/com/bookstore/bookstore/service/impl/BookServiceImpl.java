package com.bookstore.bookstore.service.impl;

import com.bookstore.bookstore.Mapper.BookMapper;
import com.bookstore.bookstore.model.BookCodeRequest;
import com.bookstore.bookstore.model.BookRequest;
import com.bookstore.bookstore.model.BookUpdateRequest;
import com.bookstore.bookstore.model.ServerResponse;
import com.bookstore.bookstore.service.BookService;
import com.bookstore.bookstore.util.ResponseUtility;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class BookServiceImpl implements BookService {
    @Autowired
    private BookMapper bookMapper;


    @Override
    public ServerResponse createBook(BookRequest bookRequest) {
        bookMapper.saveBookDetails(bookRequest);
        return ResponseUtility.getSuccessfulServerResponse("Book Created Successfully");
    }

    @Override
    @CachePut(value = "book", key = "#bookUpdateRequest.bookCode")
    public ServerResponse updateBook(BookUpdateRequest bookUpdateRequest) {
        bookMapper.updateBookDetails(bookUpdateRequest);
        return  ResponseUtility.getSuccessfulServerResponse("Book Updated Successfully");
    }

    @Override
    @CacheEvict(value = "book", key = "#bookCodeRequest.bookCode")
    public ServerResponse deleteBook(BookCodeRequest bookCodeRequest) {
        bookMapper.deleteBookDetails(bookCodeRequest);
        return  ResponseUtility.getSuccessfulServerResponse("Book Deleted Successfully");
    }

    @Override
    @Cacheable(value = "book", key = "#bookCodeRequest.bookCode")
    public ServerResponse getBookByCode(BookCodeRequest bookCodeRequest) {
       bookMapper.findByBookCode(bookCodeRequest);
       return ResponseUtility.getSuccessfulServerResponse(bookMapper.findByBookCode(bookCodeRequest),"Book Found Successfully");
    }

    @Override
    public ServerResponse getAllBooks(Pageable pageable) {
        return ResponseUtility.getSuccessfulServerResponse(bookMapper.findAllBooks(),"Books Found Successfully");
    }

    @Override
    public ServerResponse findAllBooksByCategory(String bookName) {
        return ResponseUtility.getSuccessfulServerResponse(bookMapper.findAllBooksByCategory(bookName),"Books Found Successfully");

    }
}
