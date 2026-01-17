package com.bookstore.api.controller;

import com.bookstore.api.dto.BookRequest;
import com.bookstore.api.dto.BookResponse;
import com.bookstore.api.dto.PageResponse;
import com.bookstore.api.service.BookService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import com.bookstore.api.security.JwtService;
import com.bookstore.api.security.CustomUserDetailsService;

import java.math.BigDecimal;
import java.util.Arrays;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BookController.class)
class BookControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private BookService bookService;

    @MockitoBean
    private JwtService jwtService;

    @MockitoBean
    private CustomUserDetailsService customUserDetailsService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testGetAllBooks_Success() throws Exception {
        PageResponse<BookResponse> pageResponse = new PageResponse<>();
        pageResponse.setContent(Arrays.asList(new BookResponse()));
        pageResponse.setPage(0);
        pageResponse.setSize(10);
        pageResponse.setTotalElements(1L);
        pageResponse.setTotalPages(1);

        when(bookService.getAllBooks(anyInt(), anyInt(), any(), any(), any())).thenReturn(pageResponse);

        mockMvc.perform(get("/api/books"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray());
    }

    @Test
    void testGetBookById_Success() throws Exception {
        BookResponse response = new BookResponse();
        response.setId(1L);
        response.setTitle("Test Book");

        when(bookService.getBookById(1L)).thenReturn(response);

        mockMvc.perform(get("/api/books/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.title").value("Test Book"));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void testCreateBook_Success() throws Exception {
        BookRequest request = new BookRequest();
        request.setTitle("New Book");
        request.setAuthor("Author");
        request.setGenre("Fiction");
        request.setIsbn("1234567890");
        request.setPrice(new BigDecimal("29.99"));
        request.setStockQuantity(10);

        BookResponse response = new BookResponse();
        response.setId(1L);
        response.setTitle("New Book");

        when(bookService.createBook(any(BookRequest.class))).thenReturn(response);

        mockMvc.perform(post("/api/books")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L));
    }
}
