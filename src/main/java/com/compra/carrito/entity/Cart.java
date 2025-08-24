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
@Table(value = "cart")
public class Cart {
    @Id
    @Column(value = "cart_id")
    private String cartId;
    @Column(value = "client_id")
    private String clientId;
}
