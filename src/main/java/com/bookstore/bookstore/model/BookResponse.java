package com.bookstore.bookstore.model;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class BookResponse {
    String bookName;
    String author;
    String category;
    String price;
    String status;
}
