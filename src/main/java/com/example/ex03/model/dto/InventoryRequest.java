package com.example.ex03.model.dto;
import lombok.Data;

@Data
public class InventoryRequest {
    private String sku;
    private Long quantity;
    private Long keeperId;
}