package com.walletcore.wallet_service.service;

import com.walletcore.wallet_service.enums.TransactionStatus;
import com.walletcore.wallet_service.enums.TransactionType;
import com.walletcore.wallet_service.exception.ConflictException;
import com.walletcore.wallet_service.repository.TransactionRepository;
import org.springframework.stereotype.Service;

@Service
public class TransactionValidationService {

    public void validateTransactionForProcessing(TransactionStatus transactionStatus){
        if (!TransactionStatus.PENDING.equals(transactionStatus)
                && !TransactionStatus.IN_PROGRESS.equals(transactionStatus) ){
            throw new ConflictException("Invalid transaction status");
        }
    }

    public void validateTransactionIsPending(TransactionStatus transactionStatus){
        if (!TransactionStatus.PENDING.equals(transactionStatus)){
            throw new ConflictException("Invalid transaction status");
        }
    }

    public void validateTransactionForTopUp(TransactionType transactionType){
        if (!TransactionType.TOP_UP.equals(transactionType)){
            throw new ConflictException("Invalid transaction type");
        }
    }
}
