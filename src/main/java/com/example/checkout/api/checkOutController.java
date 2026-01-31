package com.example.checkout.api;

import com.example.checkout.api.dto.checkoutRequest;
import com.example.checkout.api.dto.checkoutResponse;
import com.example.checkout.domain.service.checkoutService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/checkout")
public class checkOutController {

    private final checkoutService checkoutService;

    @Autowired
    public checkOutController(checkoutService checkoutService) {
        this.checkoutService = checkoutService;
    }

    @PostMapping
    public ResponseEntity<checkoutResponse> processCheckout(@RequestBody checkoutRequest request) {
        checkoutResponse response = checkoutService.processCheckout(request);
        return ResponseEntity.ok(response);
    }
}
