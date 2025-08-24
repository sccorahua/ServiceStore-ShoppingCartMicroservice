package com.compra.carrito.controller;

import com.compra.carrito.dto.CartDto;
import com.compra.carrito.service.CartService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/cart")
@AllArgsConstructor
public class CartController {

    private final CartService cartService;

    @GetMapping("/{cartId}")
    public Mono<ResponseEntity<CartDto>> getCartById(@PathVariable String cartId) {
        return cartService.getCartById(cartId)
                .map(cartDto -> {
                    return ResponseEntity.ok().body(cartDto);
                });
    }
}
