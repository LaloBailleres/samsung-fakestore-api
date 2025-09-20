package com.samsung.fakestore.dto;

import java.util.Collections;
import java.util.List;

public class OrderViewDTO {
    private int cartId;
    private String date;
    private UserSummary user;
    private int totalItems;
    private double totalAmount;
    private List<Line> lines;

    public int getCartId() { return cartId; }
    public void setCartId(int cartId) { this.cartId = cartId; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public UserSummary getUser() { return user; }
    public void setUser(UserSummary user) { this.user = user; }

    public int getTotalItems() { return totalItems; }
    public void setTotalItems(int totalItems) { this.totalItems = totalItems; }

    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }

    public List<Line> getLines() { return lines == null ? Collections.emptyList() : lines; }
    public void setLines(List<Line> lines) { this.lines = lines; }

    // ===== nested DTOs =====
    public static class UserSummary {
        private int id;
        private String username;
        private String email;

        public int getId() { return id; }
        public void setId(int id) { this.id = id; }
        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
    }

    public static class Line {
        private int productId;
        private String title;
        private String category;
        private double price;
        private int quantity;
        private double subtotal;

        public int getProductId() { return productId; }
        public void setProductId(int productId) { this.productId = productId; }
        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }
        public String getCategory() { return category; }
        public void setCategory(String category) { this.category = category; }
        public double getPrice() { return price; }
        public void setPrice(double price) { this.price = price; }
        public int getQuantity() { return quantity; }
        public void setQuantity(int quantity) { this.quantity = quantity; }
        public double getSubtotal() { return subtotal; }
        public void setSubtotal(double subtotal) { this.subtotal = subtotal; }
    }
}
