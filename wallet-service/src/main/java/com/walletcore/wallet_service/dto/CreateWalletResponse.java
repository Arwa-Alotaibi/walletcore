package com.walletcore.wallet_service.dto;

import com.walletcore.wallet_service.enums.Currency;
import com.walletcore.wallet_service.enums.WalletStatus;
import com.walletcore.wallet_service.model.User;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CreateWalletResponse {
    private Long userId;
    private Long walletId;
    private BigDecimal balance ;
    private WalletStatus walletStatus;
    private Currency currency ;
    private LocalDateTime createdAt;

}
