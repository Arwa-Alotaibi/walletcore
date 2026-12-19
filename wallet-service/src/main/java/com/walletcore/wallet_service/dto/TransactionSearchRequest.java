package com.walletcore.wallet_service.dto;

import com.walletcore.wallet_service.enums.TransactionStatus;
import com.walletcore.wallet_service.enums.TransactionType;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransactionSearchRequest {

    private TransactionStatus status;
    private TransactionType transactionType;

    @PositiveOrZero(message = "Page must be greater than or equal to 0")
    private Integer page = 0;

    @Positive(message = "Size must be greater than 0")
    @Max(50)
    private Integer size = 10;

}
