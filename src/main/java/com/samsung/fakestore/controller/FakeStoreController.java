package com.samsung.fakestore.controller;

import com.samsung.fakestore.dto.CartDTO;
import com.samsung.fakestore.dto.OrderViewDTO;
import com.samsung.fakestore.dto.ProductDTO;
import com.samsung.fakestore.dto.UserDTO;
import com.samsung.fakestore.service.FakeStoreService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin // opcional: útil si luego el front corre en otro puerto
@RestController
@RequestMapping("/api/fakestore")
public class FakeStoreController {

    private final FakeStoreService service;

    public FakeStoreController(FakeStoreService service) {
        this.service = service;
    }

    @GetMapping("/users")
    public List<UserDTO> users() {
        return service.getUsers();
    }

    @GetMapping("/products")
    public List<ProductDTO> products() {
        return service.getProducts();
    }

    @GetMapping("/carts")
    public List<CartDTO> carts() {
        return service.getCarts();
    }

    @GetMapping("/orders")
    public List<OrderViewDTO> orders() {
        return service.getOrderViews();
    }

    @GetMapping("/orders/{id}")
    public OrderViewDTO orderById(@PathVariable int id) {
        return service.getOrderViewById(id);
    }
}
