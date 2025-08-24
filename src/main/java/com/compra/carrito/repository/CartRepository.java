package com.compra.carrito.repository;

import com.compra.carrito.entity.Cart;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CartRepository extends R2dbcRepository<Cart,String> {
}
