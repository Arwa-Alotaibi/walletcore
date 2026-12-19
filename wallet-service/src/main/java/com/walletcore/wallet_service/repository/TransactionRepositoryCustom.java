package com.walletcore.wallet_service.repository;

import com.walletcore.wallet_service.dto.TransactionSearchRequest;
import com.walletcore.wallet_service.model.Transaction;
import org.springframework.data.domain.Page;

public interface TransactionRepositoryCustom {
    Page<Transaction> searchTransactions(TransactionSearchRequest transactionSearchRequest, Long walletId);
}
