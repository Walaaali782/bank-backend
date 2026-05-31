package com.example.demo.controller;

import com.example.demo.dto.AccountResponse;
import com.example.demo.service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping("/open")
    public ResponseEntity<AccountResponse> openAccount(
            Authentication authentication,
            @RequestParam String type) {
        return ResponseEntity.ok(
            accountService.openAccount(authentication.getName(), type)
        );
    }

    @GetMapping("/my")
    public ResponseEntity<List<AccountResponse>> getMyAccounts(
            Authentication authentication) {
        return ResponseEntity.ok(
            accountService.getMyAccounts(authentication.getName())
        );
    }
}