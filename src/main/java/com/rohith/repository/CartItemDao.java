package com.rohith.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rohith.models.CartItem;

public interface CartItemDao extends JpaRepository<CartItem, Integer>{

}
