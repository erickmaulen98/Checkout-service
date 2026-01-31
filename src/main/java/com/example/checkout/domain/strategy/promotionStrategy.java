package com.example.checkout.domain.strategy;

import com.example.checkout.api.dto.checkoutRequest;
import com.example.checkout.domain.model.product;

import java.math.BigDecimal;
import java.util.Map;

public interface promotionStrategy {
    
    boolean isApplicable(checkoutRequest request);
    BigDecimal apply(checkoutRequest request, Map<String, product> productPrices);
    String getDescription();
}
