package com.d288.max.dto;

import com.d288.max.entities.Cart;
import com.d288.max.entities.CartItem;
import com.d288.max.entities.Customer;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class Purchase {
    private Customer customer;
    private Cart cart;
    private Set<CartItem> cartItems;
}
