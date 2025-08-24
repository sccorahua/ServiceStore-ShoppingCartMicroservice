package com.compra.carrito.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Table("item_cart")
public class ItemCart {
    @Id
    @Column(value = "item_cart_id")
    private Long itemCartId;
    @Column(value = "item_id")
    private String itemId;
    @Column(value = "cart_id")
    private String cartId;
    @Column(value = "quantity")
    private int quantity;
}
