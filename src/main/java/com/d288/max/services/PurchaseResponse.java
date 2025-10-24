package com.d288.max.services;

import lombok.Data;

@Data
public class PurchaseResponse {
    private String cartTrackingNumber;
    
    public PurchaseResponse() {
    }

    public PurchaseResponse(String cartTrackingNumber) {
        this.cartTrackingNumber = cartTrackingNumber;
    }
}
