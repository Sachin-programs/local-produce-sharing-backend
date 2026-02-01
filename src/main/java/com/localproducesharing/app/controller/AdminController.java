package com.localproducesharing.app.controller;

import com.localproducesharing.app.service.UserService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import com.localproducesharing.app.model.GrantCoinsRequest;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final UserService userService;



    public AdminController(UserService userService) {
        this.userService = userService;

    }

    @PostMapping("/grant-coins")
    public void grantCoins(@RequestBody @Valid GrantCoinsRequest grantCoinsRequest) {
        userService.addCoins(grantCoinsRequest.getEmail(), grantCoinsRequest.getAmount());
    }
}
