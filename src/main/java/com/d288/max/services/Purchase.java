package com.d288.max.services;

import com.d288.max.entities.Cart;
import com.d288.max.entities.CartItem;
import com.d288.max.entities.Customer;
import lombok.Data;

import java.util.Set;

@Data
public class Purchase {
    private Customer customer;
    private Cart cart;
    private Set<CartItem> cartItems;
}
