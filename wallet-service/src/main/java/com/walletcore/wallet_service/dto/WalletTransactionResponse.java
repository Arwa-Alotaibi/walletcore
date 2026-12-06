package com.walletcore.wallet_service.dto;

import com.walletcore.wallet_service.enums.Currency;
import com.walletcore.wallet_service.enums.TransactionStatus;
import com.walletcore.wallet_service.enums.TransactionType;
import com.walletcore.wallet_service.enums.WalletStatus;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class WalletTransactionResponse {
    private Long transactionId;
    private TransactionType transactionType;
    private TransactionStatus transactionStatus;
    private BigDecimal amount;
    private String rejectionReason;
    private Currency currency;
    private BigDecimal balanceAfter;
    private Long walletId;
    private WalletStatus walletStatus;
    private LocalDateTime createdAt;


}


