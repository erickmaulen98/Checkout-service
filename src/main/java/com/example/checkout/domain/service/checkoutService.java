package com.example.checkout.domain.service;

import com.example.checkout.api.dto.checkoutRequest;
import com.example.checkout.api.dto.checkoutResponse;
import com.example.checkout.domain.model.product;
import com.example.checkout.domain.strategy.promotionStrategy;
import com.example.checkout.infrastructure.repository.productRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class checkoutService {

    private final productRepository productRepository;
    private final List<promotionStrategy> promotionStrategies;

    @Autowired
    public checkoutService(productRepository productRepository, List<promotionStrategy> promotionStrategies) {
        this.productRepository = productRepository;
        this.promotionStrategies = promotionStrategies;
    }

    public checkoutResponse processCheckout(checkoutRequest request) {
        List<String> skus = request.getItems().stream()
                .map(checkoutRequest.Item::getSku)
                .collect(Collectors.toList());
        
        Map<String, product> productsMap = productRepository.findAllByIds(skus);

        BigDecimal subtotal = BigDecimal.ZERO;
        
        for (checkoutRequest.Item item : request.getItems()) {
            product product = productsMap.get(item.getSku());
            if (product == null) {
                throw new IllegalArgumentException("Producto no encontrado: " + item.getSku());
            }
            BigDecimal itemTotal = product.getUnitPrice().multiply(BigDecimal.valueOf(item.getQuantity()));
            subtotal = subtotal.add(itemTotal);
        }

        BigDecimal totalDiscount = BigDecimal.ZERO;
        List<checkoutResponse.AppliedDiscount> appliedDiscounts = new ArrayList<>();

        for (promotionStrategy strategy : promotionStrategies) {
            if (strategy.isApplicable(request)) {
                BigDecimal discountAmount = strategy.apply(request, productsMap);
                
                if (discountAmount.compareTo(BigDecimal.ZERO) > 0) {
                    totalDiscount = totalDiscount.add(discountAmount);
                    
                    appliedDiscounts.add(checkoutResponse.AppliedDiscount.builder()
                            .description(strategy.getDescription())
                            .amount(discountAmount)
                            .build());
                }
            }
        }

        BigDecimal finalTotal = subtotal.subtract(totalDiscount);
        if (finalTotal.compareTo(BigDecimal.ZERO) < 0) finalTotal = BigDecimal.ZERO;

        return checkoutResponse.builder()
                .subtotal(subtotal)
                .totalDiscount(totalDiscount)
                .finalTotal(finalTotal)
                .appliedDiscounts(appliedDiscounts)
                .build();
    }
}
