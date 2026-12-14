package com.walletcore.wallet_service.dto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.math.BigDecimal;


@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TransferRequestDto {

    @NotNull(message = "senderWalletId is required")
    @Positive(message = "senderWalletId must be greater than 0")
    private Long senderWalletId;


    @NotNull(message = "receiverWalletId is required")
    @Positive(message = "receiverWalletId must be greater than 0")
    private Long receiverWalletId;

    @NotNull
    @Positive
    @Digits(integer = 17, fraction = 2)
    private BigDecimal amount;
}
