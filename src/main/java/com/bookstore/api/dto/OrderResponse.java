package com.bookstore.api.dto;

import com.bookstore.api.entity.OrderStatus;
import com.bookstore.api.entity.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponse {
    private Long id;
    private UserInfo user;
    private List<OrderItemResponse> items;
    private OrderStatus status;
    private PaymentStatus paymentStatus;
    private BigDecimal totalAmount;
    private LocalDateTime createdAt;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class UserInfo {
        private Long id;
        private String name;
        private String email;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class OrderItemResponse {
        private Long id;
        private BookInfo book;
        private Integer quantity;
        private BigDecimal price;

        @Data
        @NoArgsConstructor
        @AllArgsConstructor
        public static class BookInfo {
            private Long id;
            private String title;
            private String author;
            private String isbn;
        }
    }
}

