package com.compra.carrito.service.impl;

import com.compra.carrito.dto.ItemDto;
import com.compra.carrito.service.ProductClientService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
@AllArgsConstructor
public class ProductClientServiceImpl implements ProductClientService {

    private final WebClient webClient;

    @Override
    public Mono<ItemDto> getItemById(String id) {
        return webClient.get()
                .uri("/{id}", id)
                .retrieve()
                .bodyToMono(ItemDto.class)
                .onErrorResume(throwable ->  Mono.error(new Exception(throwable.getMessage())));
    }
}
