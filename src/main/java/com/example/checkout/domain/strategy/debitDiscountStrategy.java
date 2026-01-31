package com.example.checkout.domain.strategy;

import com.example.checkout.api.dto.checkoutRequest;
import com.example.checkout.domain.model.paymentMethod;
import com.example.checkout.domain.model.product;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Map;

@Component
public class debitDiscountStrategy implements promotionStrategy {

    private static final BigDecimal DISCOUNT_RATE = new BigDecimal("0.10"); // 10%

    @Override
    public boolean isApplicable(checkoutRequest request) {
        return paymentMethod.DEBIT.equals(request.getPaymentMethod());
    }

    @Override
    public BigDecimal apply(checkoutRequest request, Map<String, product> productPrices) {
        BigDecimal tempSubtotal = request.getItems().stream()
            .map(item -> {
                product p = productPrices.get(item.getSku());
                return p.getUnitPrice().multiply(BigDecimal.valueOf(item.getQuantity()));
            })
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        return tempSubtotal.multiply(DISCOUNT_RATE);
    }

    @Override
    public String getDescription() {
        return "Descuento por pago con Débito (10%)";
    }
}
