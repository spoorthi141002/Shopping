package com.example.demo.control;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.OrderEntity;
import com.example.demo.service.OrderService;

import java.net.URI;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService svc;

    public OrderController(OrderService svc) {
        this.svc = svc;
    }

    // Request body: { "userId": 1, "productId": 2, "quantity": 3 }
    @PostMapping
    public ResponseEntity<?> placeOrder(@RequestBody Map<String, Object> payload) {
        try {
            Long userId = ((Number) payload.get("userId")).longValue();
            Long productId = ((Number) payload.get("productId")).longValue();
            Integer quantity = ((Number) payload.get("quantity")).intValue();

            OrderEntity created = svc.placeOrder(userId, productId, quantity);
            return ResponseEntity.created(URI.create("/api/orders/" + created.getId())).body(created);
        } catch (NullPointerException | ClassCastException e) {
            return ResponseEntity.badRequest().body("Invalid payload. Required fields: userId, productId, quantity");
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        } catch (Exception ex) {
            return ResponseEntity.status(500).body("Error placing order: " + ex.getMessage());
        }
    }

    @GetMapping
    public List<OrderEntity> list() {
        return svc.listOrders();
    }

    @GetMapping("/user/{userId}")
    public List<OrderEntity> byUser(@PathVariable Long userId) {
        return svc.getOrdersByUser(userId);
    }
}
