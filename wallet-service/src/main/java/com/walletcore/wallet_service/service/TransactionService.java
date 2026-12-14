package com.walletcore.wallet_service.service;

import com.walletcore.wallet_service.dto.TransferRequestDto;
import com.walletcore.wallet_service.dto.WalletAmountRequest;
import com.walletcore.wallet_service.dto.WalletTransactionResponse;
import org.springframework.stereotype.Service;

@Service
public interface TransactionService {
    WalletTransactionResponse topUp(Long walletId, WalletAmountRequest walletAmountRequest);
    WalletTransactionResponse withdraw(Long walletId, WalletAmountRequest walletAmountRequest);
    WalletTransactionResponse transfer(TransferRequestDto transferRequestDto);
}
