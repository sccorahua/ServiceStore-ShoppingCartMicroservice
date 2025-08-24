package com.compra.carrito.mapper;

import com.compra.carrito.dto.CartDto;
import com.compra.carrito.entity.Cart;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CartMapper {
    CartDto toDto(Cart cart);
    Cart toEntity(CartDto cartDto);
    List<CartDto> toDtoList(List<Cart> carts);
    List<Cart> toEntityList(List<CartDto> cartDtos);
}
