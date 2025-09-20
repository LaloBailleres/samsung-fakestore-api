package com.samsung.fakestore.service;

import com.samsung.fakestore.dto.CartDTO;
import com.samsung.fakestore.dto.CartDTO.CartProduct;
import com.samsung.fakestore.dto.OrderViewDTO;
import com.samsung.fakestore.dto.ProductDTO;
import com.samsung.fakestore.dto.UserDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class FakeStoreService {

    private final RestClient client;

    public FakeStoreService(RestClient.Builder builder) {
        this.client = builder.baseUrl("https://fakestoreapi.com").build();
    }

    public List<UserDTO> getUsers() {
        UserDTO[] body = client.get().uri("/users").retrieve().body(UserDTO[].class);
        return Arrays.asList(body != null ? body : new UserDTO[0]);
    }

    public List<ProductDTO> getProducts() {
        ProductDTO[] body = client.get().uri("/products").retrieve().body(ProductDTO[].class);
        return Arrays.asList(body != null ? body : new ProductDTO[0]);
    }

    public List<CartDTO> getCarts() {
        CartDTO[] body = client.get().uri("/carts").retrieve().body(CartDTO[].class);
        return Arrays.asList(body != null ? body : new CartDTO[0]);
    }

    // ------- DTO combinado para órdenes -------
    public List<OrderViewDTO> getOrderViews() {
        List<CartDTO> carts = getCarts();
        Map<Integer, UserDTO> users = getUsers().stream()
                .collect(Collectors.toMap(UserDTO::getId, u -> u));
        Map<Integer, ProductDTO> products = getProducts().stream()
                .collect(Collectors.toMap(ProductDTO::getId, p -> p));

        List<OrderViewDTO> orders = new ArrayList<>();
        for (CartDTO cart : carts) {
            OrderViewDTO ov = new OrderViewDTO();
            ov.setCartId(cart.getId());
            ov.setDate(cart.getDate());

            // user
            UserDTO u = users.get(cart.getUserId());
            OrderViewDTO.UserSummary us = new OrderViewDTO.UserSummary();
            if (u != null) {
                us.setId(u.getId());
                us.setUsername(u.getUsername());
                us.setEmail(u.getEmail());
            }
            ov.setUser(us);

            // lines & totals
            int totalItems = 0;
            double totalAmount = 0.0;
            List<OrderViewDTO.Line> lines = new ArrayList<>();
            if (cart.getProducts() != null) {
                for (CartDTO.CartProduct pq : cart.getProducts()) {
                    ProductDTO p = products.get(pq.getProductId());
                    double price = p != null ? p.getPrice() : 0.0;
                    int qty = pq.getQuantity();
                    double subtotal = price * qty;

                    OrderViewDTO.Line line = new OrderViewDTO.Line();
                    line.setProductId(pq.getProductId());
                    line.setQuantity(qty);
                    line.setPrice(price);
                    line.setSubtotal(subtotal);
                    if (p != null) {
                        line.setTitle(p.getTitle());
                        line.setCategory(p.getCategory());
                    }

                    lines.add(line);
                    totalItems += qty;
                    totalAmount += subtotal;
                }
            }
            ov.setLines(lines);
            ov.setTotalItems(totalItems);
            ov.setTotalAmount(totalAmount);

            orders.add(ov);
        }
        return orders;
    }

    public OrderViewDTO getOrderViewById(int id) {
        for (OrderViewDTO ov : getOrderViews()) {
            if (ov.getCartId() == id) return ov;
        }
        return null;
    }
}
