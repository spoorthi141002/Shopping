package com.example.demo.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.entity.OrderEntity;
import com.example.demo.entity.Product;
import com.example.demo.entity.User;
import com.example.demo.repository.OrderRepository;
import com.example.demo.repository.ProductRepository;
import com.example.demo.repository.UserRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepo;
    private final UserRepository userRepo;
    private final ProductRepository productRepo;

    public OrderServiceImpl(OrderRepository orderRepo, UserRepository userRepo, ProductRepository productRepo) {
        this.orderRepo = orderRepo;
        this.userRepo = userRepo;
        this.productRepo = productRepo;
    }

    @Override
    public OrderEntity placeOrder(Long userId, Long productId, Integer quantity) {
        if (quantity == null || quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }

        User user = userRepo.findById(userId).orElseThrow(() -> new IllegalArgumentException("User not found"));
        Product product = productRepo.findById(productId).orElseThrow(() -> new IllegalArgumentException("Product not found"));

        if (product.getStock() < quantity) {
            throw new IllegalArgumentException("Not enough stock");
        }

        product.setStock(product.getStock() - quantity);
        productRepo.save(product);

        double total = product.getPrice() * quantity;
        OrderEntity order = new OrderEntity();
        order.setUser(user);
        order.setProduct(product);
        order.setQuantity(quantity);
        order.setTotalPrice(total);
        order.setCreatedAt(LocalDateTime.now());

        return orderRepo.save(order);
    }

    @Override
    public List<OrderEntity> listOrders() {
        return orderRepo.findAll();
    }

    @Override
    public List<OrderEntity> getOrdersByUser(Long userId) {
        return orderRepo.findByUserId(userId);
    }
}
