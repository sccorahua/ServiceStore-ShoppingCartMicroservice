package com.compra.carrito.service.impl;

import com.compra.carrito.dto.ItemCartDto;
import com.compra.carrito.mapper.ItemCartMapper;
import com.compra.carrito.repository.ItemCartRepository;
import com.compra.carrito.service.ItemCartService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
@AllArgsConstructor
public class ItemCartServiceImpl implements ItemCartService {

    private final ItemCartRepository itemCartRepository;
    private final ItemCartMapper itemCartMapper;

    @Override
    public Flux<ItemCartDto> getCartsItemByIdCart(String cartId) {
        return itemCartRepository.finByIdCart(cartId)
                .map(itemCartMapper::toDto);
    }
}
