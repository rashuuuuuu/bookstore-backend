package com.bookstore.bookstore.model;

import com.bookstore.bookstore.Aspect.UniqueBookCode;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookRequest {

    @NotNull
    private String name;
    @NotNull @UniqueBookCode
    private String bookCode;
    @NotNull
    private String description;
    private String icon;
    private String author;
    private String publisher;
    private String category;
    private Double price;


}
