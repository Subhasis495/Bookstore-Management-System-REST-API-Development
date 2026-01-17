package com.bookstore.api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookResponse {
    private Long id;
    private String title;
    private String author;
    private String genre;
    private String isbn;
    private BigDecimal price;
    private String description;
    private Integer stockQuantity;
    private String imageUrl;
}

