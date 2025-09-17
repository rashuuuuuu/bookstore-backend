package com.bookstore.bookstore.entity;

import com.bookstore.bookstore.entity.abstractentity.AbstractEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="book")
public class Book extends AbstractEntity {

    @Column(name="name",nullable=false)
    private String name;

    @Column(name="book_code",nullable=false)
    private String bookCode;

    @Column(name = "description", nullable = false)
    private String description;

    @Column(name="icon",nullable=false)
    private String icon;

    @Column(name="price",nullable=false)
    private Double price;

    @Column(name="author",nullable=false)
    private String author;

    @Column(name="publisher",nullable=false)
    private String publisher;

    @Column(name="category",nullable=false)
    private String category;

    @Column(name="status",nullable=false)
    private String status;

}
