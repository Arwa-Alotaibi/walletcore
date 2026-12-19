package com.walletcore.wallet_service.service;

import com.walletcore.wallet_service.dto.*;
import org.springframework.stereotype.Service;

@Service
public interface TransactionService {
    WalletTransactionResponse topUp(Long walletId, WalletAmountRequest walletAmountRequest);
    WalletTransactionResponse withdraw(Long walletId, WalletAmountRequest walletAmountRequest);
    WalletTransactionResponse transfer(TransferRequestDto transferRequestDto);
    TransactionSearchResponse searchTransactions(TransactionSearchRequest transactionSearchRequest , Long walletId);

}
