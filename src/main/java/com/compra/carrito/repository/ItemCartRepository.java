package com.compra.carrito.repository;

import com.compra.carrito.entity.ItemCart;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
public interface ItemCartRepository extends R2dbcRepository<ItemCart,Long> {

    @Query("SELECT * FROM item_cart WHERE cart_id = $1")
    Flux<ItemCart> finByIdCart(String idCart);
}
