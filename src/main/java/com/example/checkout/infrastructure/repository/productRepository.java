package com.example.checkout.infrastructure.repository;

import com.example.checkout.domain.model.product;
import org.springframework.stereotype.Component;
import jakarta.annotation.PostConstruct;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Component
public class productRepository {

    private final Map<String, product> database = new HashMap<>();

    @PostConstruct
    public void init() {
        database.put("p-001", new product("p-001", "Smartphone Modelo X", new BigDecimal("500.00")));
        database.put("p-010", new product("p-010", "Funda Protectora", new BigDecimal("20.00")));
        database.put("p-003", new product("p-003", "Cargador Rápido", new BigDecimal("50.00")));
    }

    public Optional<product> findBySku(String sku) {
        return Optional.ofNullable(database.get(sku));
    }
    
    public Map<String, product> findAllByIds(Iterable<String> skus) {
        Map<String, product> result = new HashMap<>();
        skus.forEach(sku -> {
            product p = database.get(sku);
            if(p != null) result.put(sku, p);
        });
        return result;
    }
}