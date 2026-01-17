package com.bookstore.api.service;

import com.bookstore.api.dto.BookRequest;
import com.bookstore.api.dto.BookResponse;
import com.bookstore.api.dto.PageResponse;
import com.bookstore.api.entity.Book;
import com.bookstore.api.exception.ResourceNotFoundException;
import com.bookstore.api.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Collectors;

@Service
@Transactional
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    public PageResponse<BookResponse> getAllBooks(int page, int size, String title, String author, String genre) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Book> bookPage;

        if (title != null && !title.isEmpty() || author != null && !author.isEmpty() || genre != null && !genre.isEmpty()) {
            bookPage = bookRepository.searchBooks(title, author, genre, pageable);
        } else {
            bookPage = bookRepository.findAll(pageable);
        }

        return convertToPageResponse(bookPage);
    }

    public BookResponse getBookById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
        return convertToResponse(book);
    }

    public BookResponse createBook(BookRequest request) {
        Book book = new Book();
        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setGenre(request.getGenre());
        book.setIsbn(request.getIsbn());
        book.setPrice(request.getPrice());
        book.setDescription(request.getDescription());
        book.setStockQuantity(request.getStockQuantity());
        book.setImageUrl(request.getImageUrl());

        book = bookRepository.save(book);
        return convertToResponse(book);
    }

    public BookResponse updateBook(Long id, BookRequest request) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));

        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setGenre(request.getGenre());
        book.setIsbn(request.getIsbn());
        book.setPrice(request.getPrice());
        book.setDescription(request.getDescription());
        book.setStockQuantity(request.getStockQuantity());
        book.setImageUrl(request.getImageUrl());

        book = bookRepository.save(book);
        return convertToResponse(book);
    }

    public void deleteBook(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new ResourceNotFoundException("Book not found with id: " + id);
        }
        bookRepository.deleteById(id);
    }

    public void updateStock(Long bookId, Integer quantity) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + bookId));
        book.setStockQuantity(book.getStockQuantity() - quantity);
        bookRepository.save(book);
    }

    private BookResponse convertToResponse(Book book) {
        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getGenre(),
                book.getIsbn(),
                book.getPrice(),
                book.getDescription(),
                book.getStockQuantity(),
                book.getImageUrl()
        );
    }

    private PageResponse<BookResponse> convertToPageResponse(Page<Book> bookPage) {
        return new PageResponse<>(
                bookPage.getContent().stream()
                        .map(this::convertToResponse)
                        .collect(Collectors.toList()),
                bookPage.getNumber(),
                bookPage.getSize(),
                bookPage.getTotalElements(),
                bookPage.getTotalPages(),
                bookPage.isLast(),
                bookPage.isFirst()
        );
    }
}

