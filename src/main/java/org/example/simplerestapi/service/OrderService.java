package org.example.simplerestapi.service;


import org.example.simplerestapi.model.Order;
import org.example.simplerestapi.model.Product;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class OrderService {

    private final Map<String, Order> orders = new HashMap<>();

    public Order createOrder(Order order) {
        orders.put(order.getId(), order);
        return order;
    }

    public Order getOrder(String id) {
        return orders.get(id);
    }

    public Order updateOrder(String id, Order updatedOrder) {
        if (orders.containsKey(id)) {
            updatedOrder.setId(id);
            orders.put(id, updatedOrder);
            return updatedOrder;
        }

        return null;
    }

    public Map<String, Order> getOrders() {
        return orders;
    }

    public Order addProductToOrder(String orderId, Product product) {
        Order order = orders.get(orderId);
        if (order != null) {
            order.getProducts().add(product);
            return order;
        }
        return null;
    }

    public Order removeProductFromOrder(String orderId, String productId) {
        Order order = orders.get(orderId);
        if (order != null) {
            order.getProducts().removeIf(p -> p.getId().equals(productId));
            return order;
        }
        return null;
    }

    public void removeOrder(String orderId) {
        orders.remove(orderId);
    }
}
