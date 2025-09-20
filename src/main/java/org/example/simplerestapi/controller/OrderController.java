package org.example.simplerestapi.controller;

import org.example.simplerestapi.model.Order;
import org.example.simplerestapi.model.Product;
import org.example.simplerestapi.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    public Order createOrder(@RequestBody Order order) {
        return service.createOrder(order);
    }

    @GetMapping("/{id}")
    public Order getOrder(@PathVariable String id) {
        return service.getOrder(id);
    }

    @GetMapping()
    public Map<String, Order> getOrders() {
        return service.getOrders();
    }

    @PutMapping("/{id}")
    public Order updateOrder(@PathVariable String id, @RequestBody Order updatedOrder) {
        return service.updateOrder(id, updatedOrder);
    }

    @PatchMapping("/{id}/products")
    public Order addProductToOrder(@PathVariable String id, @RequestBody Product product) {
        return service.addProductToOrder(id, product);
    }

    @DeleteMapping("/{orderId}/products/{productId}")
    public Order removeProductFromOrder(@PathVariable String orderId, @PathVariable String productId) {
        return service.removeProductFromOrder(orderId, productId);
    }

    @DeleteMapping("/{id}")
    public void deleteOrder(@PathVariable String id) {
        service.removeOrder(id);
    }
}
