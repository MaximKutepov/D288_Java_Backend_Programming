package com.d288.max.services;

import com.d288.max.dao.CartRepository;
import com.d288.max.dto.Purchase;
import com.d288.max.dto.PurchaseResponse;
import com.d288.max.entities.Cart;
import com.d288.max.entities.CartItem;
import com.d288.max.entities.Customer;
import com.d288.max.entities.StatusType;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.UUID;

@Service
public class CheckoutServiceImpl implements  CheckoutService{

    private CartRepository cartRepository;

    public CheckoutServiceImpl(CartRepository cartRepository){
        this.cartRepository = cartRepository;
    }

    @Override
    @Transactional
    public PurchaseResponse placeOrder(Purchase purchase) {

        Cart cart = purchase.getCart();

        String cartTrackingNumber = generateCartTrackingNumber();
        cart.setOrderTrackingNumber(cartTrackingNumber);

        Set<CartItem> cartItems = purchase.getCartItems();
        cartItems.forEach(item -> cart.add(item));

        Customer customer = purchase.getCustomer();

        cart.setCustomer(customer);

        cart.setStatus(StatusType.ordered);

        //cartRepository.save(cart);

        System.out.println("Generated Tracking Number: " + cartTrackingNumber);

        return new PurchaseResponse(cartTrackingNumber);

    }

    private String generateCartTrackingNumber() {
        return UUID.randomUUID().toString();
    }
}
