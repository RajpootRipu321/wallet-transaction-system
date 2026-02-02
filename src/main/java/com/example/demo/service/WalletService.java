package com.example.demo.service;

import com.example.demo.dto.WalletRequest;
import com.example.demo.model.Wallet;
import com.example.demo.repository.WalletRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class WalletService {
    private final WalletRepository repository;

    @Transactional
    public void process(WalletRequest request) {
        Wallet wallet = repository.findByIdWithLock(request.valletId())
                .orElseThrow(() -> new RuntimeException("Wallet not found"));

        if ("DEPOSIT".equalsIgnoreCase(request.operationType())) {
            wallet.setBalance(wallet.getBalance() + request.amount());
        } else if ("WITHDRAW".equalsIgnoreCase(request.operationType())) {
            if (wallet.getBalance() < request.amount()) {
                throw new RuntimeException("Insufficient funds");
            }
            wallet.setBalance(wallet.getBalance() - request.amount());
        }
        repository.save(wallet);
    }

    public Long getBalance(UUID id) {
        return repository.findById(id)
                .map(Wallet::getBalance)
                .orElseThrow(() -> new RuntimeException("Wallet not found"));
    }
}