package com.localproducesharing.app.controller;

import com.localproducesharing.app.model.ProduceRequest;
import com.localproducesharing.app.model.ProduceResponse;
import com.localproducesharing.app.service.ProduceService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produce")
public class ProduceController {

    private final ProduceService produceService;

    public ProduceController(ProduceService produceService) {
        this.produceService = produceService;
    }

    // SELLER uploads produce
    @PreAuthorize("hasRole('USER')")
    @PostMapping
    public ProduceResponse addProduce(
            @Valid @RequestBody ProduceRequest request,
            Authentication authentication) {

        return produceService.addProduce(
                authentication.getName(),
                request
        );
    }

    // BUYERS browse inventory
    @GetMapping
    public Page<ProduceResponse> browseProduce(Pageable pageable) {
        return produceService.browseAll(pageable);
    }
}
