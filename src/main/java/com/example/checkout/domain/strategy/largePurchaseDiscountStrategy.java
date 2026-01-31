package com.example.checkout.domain.strategy;

import com.example.checkout.api.dto.checkoutRequest;
import com.example.checkout.domain.model.product;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.util.Map;

@Component
public class largePurchaseDiscountStrategy implements promotionStrategy {

    @Override
    public boolean isApplicable(checkoutRequest request) {
        return true; 
    }

    @Override
    public BigDecimal apply(checkoutRequest request, Map<String, product> productPrices) {
        int totalItems = request.getItems().stream().mapToInt(item -> item.getQuantity()).sum();
        
        if (totalItems >= 5) {
            return new BigDecimal("50.00");
        }
        return BigDecimal.ZERO;
    }

    @Override
    public String getDescription() {
        return "Descuento por Compra Mayorista (> 5 items)";
    }
}
