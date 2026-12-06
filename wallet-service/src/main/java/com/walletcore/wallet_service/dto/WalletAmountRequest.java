package com.walletcore.wallet_service.dto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class WalletAmountRequest {
    @NotNull
    @Positive
    @Digits(integer = 17, fraction = 2)
    private BigDecimal amount;
}
