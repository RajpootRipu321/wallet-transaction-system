package com.example.demo.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.util.UUID;

public record WalletRequest(
        @NotNull UUID valletId,
        @NotNull String operationType,
        @NotNull @Positive Long amount
) {}