package com.compra.carrito.service.impl;

import com.compra.carrito.dto.CartDto;
import com.compra.carrito.dto.ItemCartDto;
import com.compra.carrito.dto.ItemDto;
import com.compra.carrito.entity.Cart;
import com.compra.carrito.mapper.CartMapper;
import com.compra.carrito.repository.CartRepository;
import com.compra.carrito.service.CartService;
import com.compra.carrito.service.ItemCartService;
import com.compra.carrito.service.ProductClientService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
@AllArgsConstructor
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;
    private final CartMapper cartMapper;
    private final ItemCartService itemCartService;
    private final ProductClientService productClientService;

    @Override
    public Mono<CartDto> getCartById(String cartId) {
        return cartRepository.findById(cartId)
                .map(cartMapper::toDto)
                .flatMap(cartDto ->
                    itemCartService.getCartsItemByIdCart(cartDto.getCartId())
                            .flatMap(itemCartDto ->
                                productClientService.getItemById(itemCartDto.getItemId()).defaultIfEmpty(new ItemDto())
                                        .map(itemDto -> {
                                    itemDto.setQuantity(itemCartDto.getQuantity());
                                    return itemDto;
                                })
                            )
                            .collectList()
                            .map(objectList -> {
                                cartDto.setListItemCarts(objectList);
                                return cartDto;
                            })
                );
    }

    @Override
    public Mono<CartDto> saveCart(Cart cart) {
        return null;
    }
}
