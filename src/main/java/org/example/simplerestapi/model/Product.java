package org.example.simplerestapi.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class Product {

    private String id;
    private String name;
    private String description;
}
