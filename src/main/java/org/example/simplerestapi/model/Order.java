package org.example.simplerestapi.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@Data
public class Order {

    private String id;
    private String customerName;
    private List<Product> products = new ArrayList<>();
}
