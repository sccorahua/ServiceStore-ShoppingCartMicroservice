package com.compra.carrito.service;

import com.compra.carrito.dto.CartDto;
import com.compra.carrito.dto.ItemCartDto;
import com.compra.carrito.dto.ItemDto;
import com.compra.carrito.entity.Cart;
import com.compra.carrito.mapper.CartMapper;
import com.compra.carrito.repository.CartRepository;
import com.compra.carrito.service.impl.CartServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.math.BigDecimal;
import java.util.List;

@ExtendWith(MockitoExtension.class)
public class CartServiceImplTest {

    @Mock
    private CartRepository cartRepository;

    @Mock
    private CartMapper cartMapper;

    @Mock
    private ItemCartService itemCartService;

    @Mock
    private ProductClientService productClientService;

    @InjectMocks
    private CartServiceImpl cartService;

    @Test
    void getCartById_should_return_cart() {
        Cart cart = new Cart();
        cart.setCartId("C01");

        CartDto cartDto = new CartDto();
        cartDto.setCartId("C01");

        ItemCartDto itemCartDto = new ItemCartDto();
        itemCartDto.setItemId("PR01");
        itemCartDto.setQuantity(2);

        ItemDto itemDto = new ItemDto();
        itemDto.setItemId("PR01");
        itemDto.setItemName("Cuaderno");
        itemDto.setPrice(BigDecimal.valueOf(10.00));

        Mockito.when(cartRepository.findById("C01")).thenReturn(Mono.just(cart));
        Mockito.when(cartMapper.toDto(cart)).thenReturn(cartDto);
        Mockito.when(itemCartService.getCartsItemByIdCart("C01")).thenReturn(Flux.just(itemCartDto));
        Mockito.when(productClientService.getItemById("PR01")).thenReturn(Mono.just(itemDto));

        StepVerifier.create(cartService.getCartById("C01"))
                .expectNextMatches(result -> {
                    List<ItemDto> items = result.getListItemCarts();
                    return result.getCartId().equals("C01") &&
                            items.size() == 1 &&
                            items.get(0).getItemId().equals("PR01") &&
                            items.get(0).getQuantity() == 2 &&
                            items.get(0).getItemName().equals("Cuaderno");
                })
                .verifyComplete();

        Mockito.verify(cartRepository, Mockito.times(1)).findById("C01");
        Mockito.verify(cartMapper, Mockito.times(1)).toDto(cart);
        Mockito.verify(itemCartService, Mockito.times(1)).getCartsItemByIdCart("C01");
        Mockito.verify(productClientService, Mockito.times(1)).getItemById("PR01");
    }

    @Test
    void saveCart_should_return_cart() {
        Mockito.when(cartRepository.findById("C02")).thenReturn(Mono.empty());

        StepVerifier.create(cartService.getCartById("C02"))
                .verifyComplete();

        Mockito.verify(cartRepository, Mockito.times(1)).findById("C02");
        Mockito.verifyNoInteractions(cartMapper, itemCartService, productClientService);
    }
}
