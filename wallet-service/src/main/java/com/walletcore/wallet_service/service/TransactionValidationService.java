package com.walletcore.wallet_service.service;

import com.walletcore.wallet_service.enums.TransactionStatus;
import com.walletcore.wallet_service.enums.TransactionType;
import com.walletcore.wallet_service.exception.ConflictException;
import com.walletcore.wallet_service.exception.HandleArgumentException;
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


    public void validateTransactionWallets(Long receiverWalletId,
                                           Long senderWalletId,
                                           TransactionType transactionType){
        if(transactionType == null){
            throw new HandleArgumentException(
                    "Invalid type"
            );
        }
        switch(transactionType){
            case TOP_UP -> {
                if (receiverWalletId == null || senderWalletId != null) {
                    throw new IllegalArgumentException(
                            "Invalid wallets for TOP_UP");
                }
            }
            case WITHDRAWAL -> {
                if (receiverWalletId != null || senderWalletId == null) {
                    throw new IllegalArgumentException(
                            "Invalid wallets for WITHDRAWAL"
                    );
                }

            }
            case TRANSFER -> {
                if (receiverWalletId == null || senderWalletId == null) {
                    throw new IllegalArgumentException(
                            "Invalid wallets for TRANSFER"
                    );
                }
                if (receiverWalletId.equals(senderWalletId)) {
                    throw new IllegalArgumentException(
                            "Sender and receiver wallets must be different"
                    );
                }
            }
        }
    }
}
