package com.DAWApp.order_service.controller;

import com.DAWApp.order_service.dto.UserDTO;
import com.DAWApp.order_service.dto.ProductDTO;
import com.DAWApp.order_service.model.Order;
import com.DAWApp.order_service.repository.OrderRepository;
import com.DAWApp.order_service.client.UserServiceClient;
import com.DAWApp.order_service.client.ProductServiceClient;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderRepository repository;
    private final UserServiceClient userClient;
    private final ProductServiceClient productClient;

    public OrderController(OrderRepository repository, UserServiceClient userClient, ProductServiceClient productClient) {
        this.repository = repository;
        this.userClient = userClient;
        this.productClient = productClient;
    }

    // GET toate comenzile, cu detalii user și produs
    @GetMapping
    public List<Order> getAllOrders() {
        List<Order> orders = repository.findAll();
        for (Order order : orders) {
            UserDTO user = userClient.getUserById(order.getUserId());
            ProductDTO product = productClient.getProductById(order.getProductId());
            order.setUser(user);        // @Transient in Order
            order.setProduct(product);  // @Transient in Order
        }
        return orders;
    }

    // GET comenzile pentru un user anume
@GetMapping("/user/{id}")
public List<Order> getOrdersByUser(@PathVariable Long id) {
    // Folosim repository custom pentru a găsi după userId
    List<Order> orders = repository.findByUserId(id);

    for (Order order : orders) {
        UserDTO user = userClient.getUserById(order.getUserId());
        ProductDTO product = productClient.getProductById(order.getProductId());
        order.setUser(user);
        order.setProduct(product);
    }
    return orders;
}


    @PostMapping("/full")
    public Order createFullOrder(@RequestBody Order order) {
        UserDTO user = userClient.getUserById(order.getUserId());
        ProductDTO product = productClient.getProductById(order.getProductId());

        if (user == null || product == null) {
            throw new RuntimeException("User sau Product inexistent!");
        }

        order.setUser(user);
        order.setProduct(product);

        return repository.save(order);
    }

    // POST creare comanda, verificand existenta user si produs
    @PostMapping
    public Order createOrder(@RequestBody Order order) {
        UserDTO user = userClient.getUserById(order.getUserId());
        ProductDTO product = productClient.getProductById(order.getProductId());

        if (user == null || product == null) {
            throw new RuntimeException("User sau Product inexistent!");
        }

        return repository.save(order);
    }
}



