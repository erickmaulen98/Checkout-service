package com.example.checkout.api.dto;

import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
public class checkoutResponse {
    private BigDecimal subtotal;
    private BigDecimal totalDiscount; 
    private BigDecimal finalTotal;
    private List<AppliedDiscount> appliedDiscounts; 

    @Data
    @Builder
    public static class AppliedDiscount {
        private String description;
        private BigDecimal amount;
    }
}
