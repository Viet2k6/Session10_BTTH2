package com.example.session10_btth2.controller;

import com.example.session10_btth2.model.dto.UserAccountRequest;
import com.example.session10_btth2.model.entity.UserAccount;
import com.example.session10_btth2.service.UserAccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class UserAccountController {
    private final UserAccountService userAccountService;

    @PostMapping
    public ResponseEntity<UserAccount> createAccount(@RequestBody UserAccountRequest request) {
        return ResponseEntity.ok(userAccountService.createAccount(request));
    }
}
