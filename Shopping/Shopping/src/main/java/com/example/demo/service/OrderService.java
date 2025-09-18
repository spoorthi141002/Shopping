package com.example.demo.service;

import com.example.demo.entity.OrderEntity;
import com.example.demo.entity.User;
import com.example.demo.entity.Product;

import java.util.List;

public interface OrderService {
    OrderEntity placeOrder(Long userId, Long productId, Integer quantity);
    List<OrderEntity> listOrders();
    List<OrderEntity> getOrdersByUser(Long userId);
}
