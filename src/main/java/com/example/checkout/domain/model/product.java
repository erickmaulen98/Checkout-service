package com.example.checkout.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class product {
    private String sku;
    private String name;
    private BigDecimal unitPrice;
}