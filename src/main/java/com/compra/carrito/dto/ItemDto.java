package com.compra.carrito.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ItemDto {
    private String itemId;
    private String itemName;
    private Integer stock;
    private String itemDescription;
    private BigDecimal price;
    private Integer quantity;
}
