package com.compra.carrito.service;

import com.compra.carrito.dto.ItemCartDto;
import reactor.core.publisher.Flux;

public interface ItemCartService {
    Flux<ItemCartDto> getCartsItemByIdCart(String cartId);
}
