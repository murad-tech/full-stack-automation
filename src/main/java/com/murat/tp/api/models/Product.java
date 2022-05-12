package com.murat.tp.api.models;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@NoArgsConstructor
public class Product {
    private int id;
    private String name;
    private String price;
    private String brand;
    private Map<String, Object> category;
}
