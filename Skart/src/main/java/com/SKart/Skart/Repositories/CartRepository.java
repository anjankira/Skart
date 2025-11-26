package com.SKart.Skart.Repositories;

import com.SKart.Skart.Entities.Cart;
import com.SKart.Skart.Entities.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CartRepository extends JpaRepository<Cart, Integer> {
}