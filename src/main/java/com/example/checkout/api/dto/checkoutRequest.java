package com.example.checkout.api.dto;

import com.example.checkout.domain.model.paymentMethod;
import lombok.Data;
import java.util.List;

@Data
public class checkoutRequest {
    private String cartId;
    private List<Item> items;
    private paymentMethod paymentMethod;

    @Data
    public static class Item {
        private String sku;
        private int quantity;
    }
}