package com.compra.carrito.mapper;

import com.compra.carrito.dto.ItemCartDto;
import com.compra.carrito.entity.ItemCart;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ItemCartMapper {
    ItemCartDto toDto(ItemCart itemCart);
    ItemCart toEntity(ItemCartDto itemCartDto);
    List<ItemCartDto> toDtoList(List<ItemCart> itemCarts);
    List<ItemCart> toEntityList(List<ItemCartDto> itemCartDtos);
}
