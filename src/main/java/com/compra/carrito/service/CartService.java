package com.compra.carrito.service;

import com.compra.carrito.dto.CartDto;
import com.compra.carrito.entity.Cart;
import reactor.core.publisher.Mono;

public interface CartService {
    Mono<CartDto> getCartById(String cartId);
    Mono<CartDto> saveCart(Cart cart);
}
