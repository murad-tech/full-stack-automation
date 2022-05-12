package com.murat.tp.api.models;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
public class ApiResponse<T> {
    private int responseCode;
    private List<T> products;
    private List<T> brands;
}
