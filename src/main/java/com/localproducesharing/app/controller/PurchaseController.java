package com.localproducesharing.app.controller;

import com.localproducesharing.app.model.PurchaseRequest;
import com.localproducesharing.app.service.PurchaseService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/purchase")
public class PurchaseController {

    private final PurchaseService purchaseService;

    public PurchaseController(PurchaseService purchaseService) {
        this.purchaseService = purchaseService;
    }

    @PreAuthorize("hasRole('USER')")
    @PostMapping("/{produceId}")
    public void purchaseProduce(
            @PathVariable Long produceId,
            @Valid @RequestBody PurchaseRequest request,
            Authentication authentication) {

        purchaseService.purchase(
                produceId,
                authentication.getName(),
                request
        );
    }
}
