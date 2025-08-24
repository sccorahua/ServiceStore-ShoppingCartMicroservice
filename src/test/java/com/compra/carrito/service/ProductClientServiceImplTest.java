package com.compra.carrito.service;

import com.compra.carrito.dto.ItemDto;
import com.compra.carrito.service.impl.ProductClientServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClient.RequestHeadersUriSpec;
import org.springframework.web.reactive.function.client.WebClient.RequestHeadersSpec;
import org.springframework.web.reactive.function.client.WebClient.ResponseSpec;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.math.BigDecimal;
import java.util.Objects;

@ExtendWith(MockitoExtension.class)
public class ProductClientServiceImplTest {

    @Mock
    private WebClient webClient;

    @SuppressWarnings("rawtypes")
    @Mock
    private RequestHeadersUriSpec requestHeadersUriSpec;

    @SuppressWarnings("rawtypes")
    @Mock
    private RequestHeadersSpec requestHeadersSpec;

    @Mock
    private ResponseSpec responseSpec;

    @InjectMocks
    private ProductClientServiceImpl productClientService;

    private ItemDto itemDto;

    @BeforeEach
    void setUp() {
        itemDto = new ItemDto();
        itemDto.setItemId("PR20");
        itemDto.setItemName("Folder Manila");
        itemDto.setPrice(BigDecimal.valueOf(1.20));
        itemDto.setQuantity(20);
    }

    @Test
    void getItemById(){
        Mockito.when(webClient.get()).thenReturn(requestHeadersUriSpec);
        Mockito.when(requestHeadersUriSpec.uri("/{id}", "PR20")).thenReturn(requestHeadersSpec);
        Mockito.when(requestHeadersSpec.retrieve()).thenReturn(responseSpec);
        Mockito.when(responseSpec.bodyToMono(ItemDto.class)).thenReturn(Mono.just(itemDto));

        StepVerifier.create(productClientService.getItemById("PR20"))
                .expectNextMatches(item ->
                        item.getItemId().equals("PR20") &&
                                item.getItemName().equals("Folder Manila") &&
                                Objects.equals(item.getPrice(), BigDecimal.valueOf(1.20))
                )
                .verifyComplete();

        Mockito.verify(webClient, Mockito.times(1)).get();
        Mockito.verify(requestHeadersUriSpec, Mockito.times(1)).uri("/{id}", "PR20");
        Mockito.verify(requestHeadersSpec, Mockito.times(1)).retrieve();
        Mockito.verify(responseSpec, Mockito.times(1)).bodyToMono(ItemDto.class);
    }

    @Test
    void getItemByIdNotFound(){
        Mockito.when(webClient.get()).thenReturn(requestHeadersUriSpec);
        Mockito.when(requestHeadersUriSpec.uri("/{id}", "PR21")).thenReturn(requestHeadersSpec);
        Mockito.when(requestHeadersSpec.retrieve()).thenReturn(responseSpec);
        Mockito.when(responseSpec.bodyToMono(ItemDto.class))
                .thenReturn(Mono.error(new RuntimeException("Server not available")));

        StepVerifier.create(productClientService.getItemById("PR21"))
                .expectErrorMatches(throwable -> throwable instanceof Exception &&
                        throwable.getMessage().equals("Server not available"))
                .verify();
    }
}
