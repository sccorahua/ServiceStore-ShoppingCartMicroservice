package com.compra.carrito.service;

import com.compra.carrito.dto.ItemCartDto;
import com.compra.carrito.entity.ItemCart;
import com.compra.carrito.mapper.ItemCartMapper;
import com.compra.carrito.repository.ItemCartRepository;
import com.compra.carrito.service.impl.ItemCartServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;

@ExtendWith(MockitoExtension.class)
public class ItemCartServiceImplTest {

    @Mock
    private ItemCartRepository itemCartRepository;

    @Mock
    private ItemCartMapper itemCartMapper;

    @InjectMocks
    private ItemCartServiceImpl itemCartService;

    @Test
    void getCartItemById() {
        ItemCart itemCart = new ItemCart();
        itemCart.setItemCartId(1L);
        itemCart.setItemId("PR01");
        itemCart.setCartId("C01");
        itemCart.setQuantity(3);

        ItemCartDto itemCartDto = new ItemCartDto();
        itemCartDto.setItemId("PR01");
        itemCartDto.setQuantity(3);

        Mockito.when(itemCartRepository.finByIdCart("C01")).thenReturn(Flux.just(itemCart));
        Mockito.when(itemCartMapper.toDto(itemCart)).thenReturn(itemCartDto);

        StepVerifier.create(itemCartService.getCartsItemByIdCart("C01"))
                .expectNextMatches(result ->
                        result.getItemId().equals("PR01") &&
                                result.getQuantity() == 3
                )
                .verifyComplete();

        Mockito.verify(itemCartRepository, Mockito.times(1)).finByIdCart("C01");
        Mockito.verify(itemCartMapper, Mockito.times(1)).toDto(itemCart);
    }

    @Test
    void getCartItemByItemId_NotFound() {
        Mockito.when(itemCartRepository.finByIdCart("C02")).thenReturn(Flux.empty());

        StepVerifier.create(itemCartService.getCartsItemByIdCart("C02"))
                .verifyComplete();

        Mockito.verify(itemCartRepository, Mockito.times(1)).finByIdCart("C02");
        Mockito.verifyNoInteractions(itemCartMapper);
    }
}
