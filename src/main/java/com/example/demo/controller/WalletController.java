package com.example.demo.controller;

import com.example.demo.dto.WalletRequest;
import com.example.demo.service.WalletService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class WalletController {
    private final WalletService service;

    @PostMapping("/wallet")
    public ResponseEntity<Void> process(@RequestBody WalletRequest request) {
        service.process(request);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/wallets/{id}")
    public ResponseEntity<Long> getBalance(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getBalance(id));
    }
}