package com.bookstore.bookstore.model;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookUpdateRequest {
    @NotNull
    String bookCode;
    private String name;
    private String description;
    private String icon;
    private String author;
    private String publisher;
    private String category;
    private Double price;
}
