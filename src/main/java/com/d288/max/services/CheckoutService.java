package com.d288.max.services;

import com.d288.max.dto.Purchase;
import com.d288.max.dto.PurchaseResponse;

public interface CheckoutService {

    PurchaseResponse placeOrder(Purchase purchase);
}
