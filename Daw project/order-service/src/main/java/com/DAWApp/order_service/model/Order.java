package com.DAWApp.order_service.model;

import com.DAWApp.order_service.dto.UserDTO;
import com.DAWApp.order_service.dto.ProductDTO;
import jakarta.persistence.*;

@Entity
@Table(name = "orders") //
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;       // legatura catre user
    private Long productId;    // legatura catre produs
    private int quantity;

    // Campuri transient pentru a include detalii user si produs
    @Transient
    private UserDTO user;

    @Transient
    private ProductDTO product;

    // Constructor fara argumente (JPA)
    public Order() {}

    // Constructor cu argumente (optional)
    public Order(Long userId, Long productId, int quantity) {
        this.userId = userId;
        this.productId = productId;
        this.quantity = quantity;
    }

    // Getters si setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public UserDTO getUser() { return user; }
    public void setUser(UserDTO user) { this.user = user; }

    public ProductDTO getProduct() { return product; }
    public void setProduct(ProductDTO product) { this.product = product; }

    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", userId=" + userId +
                ", productId=" + productId +
                ", quantity=" + quantity +
                '}';
    }
}


