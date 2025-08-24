package com.compra.carrito.service;

import com.compra.carrito.dto.ItemDto;
import reactor.core.publisher.Mono;

public interface ProductClientService {
    Mono<ItemDto> getItemById(String id);
}
