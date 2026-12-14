package com.walletcore.wallet_service.service;


import com.walletcore.wallet_service.dto.WalletAmountRequest;
import com.walletcore.wallet_service.enums.TransactionStatus;
import com.walletcore.wallet_service.enums.TransactionType;
import com.walletcore.wallet_service.exception.ResourceNotFoundException;
import com.walletcore.wallet_service.model.Transaction;
import com.walletcore.wallet_service.model.Wallet;
import com.walletcore.wallet_service.repository.TransactionRepository;
import com.walletcore.wallet_service.repository.WalletRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import java.math.BigDecimal;

@Service
public class TransactionRecordService {
    private final WalletRepository walletRepository;
    private final TransactionRepository transactionRepository;
    private final TransactionValidationService transactionValidationService;

    public TransactionRecordService(WalletRepository walletRepository,
                                    TransactionRepository transactionRepository,
                                    TransactionValidationService transactionValidationService,
                                    WalletValidationService walletValidationService) {
        this.walletRepository = walletRepository;
        this.transactionRepository = transactionRepository;
        this.transactionValidationService = transactionValidationService;
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public Long createPendingTransaction(Long receiverWalletId, Long senderWalletId, BigDecimal amount, TransactionType transactionType){
        Wallet senderWallet = null;
        Wallet receiverWallet = null;
        transactionValidationService.validateTransactionWallets(
                receiverWalletId,
                senderWalletId,
                transactionType
        );
        if(receiverWalletId!=null){
            receiverWallet = walletRepository.findById(receiverWalletId)
                    .orElseThrow(()-> new ResourceNotFoundException("wallet is not found"));
        }
        if(senderWalletId!=null){
            senderWallet = walletRepository.findById(senderWalletId)
                    .orElseThrow(()-> new ResourceNotFoundException("wallet is not found"));
        }
        Transaction transaction = Transaction.builder()
                .transactionType(transactionType)
                .amount(amount)
                .receiverWallet(receiverWallet)
                .senderWallet(senderWallet)
                .currency(receiverWallet!=null ? receiverWallet.getCurrency() : senderWallet.getCurrency())
                .build();
        transactionRepository.save(transaction);
        return transaction.getTransactionId();
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void markAsRejected(Long transactionId , String rejectionReason){
        Transaction transaction = transactionRepository.findById(transactionId)
                .orElseThrow(()->new ResourceNotFoundException("transaction id not found"));
        transactionValidationService.validateTransactionForProcessing(transaction.getTransactionStatus());
        transaction.setTransactionStatus(TransactionStatus.REJECTED);
        transaction.setRejectionReason(rejectionReason);
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void markAsFailed(Long transactionId , String rejectionReason){
        Transaction transaction = transactionRepository.findById(transactionId)
                .orElseThrow(()->new ResourceNotFoundException("transaction id not found"));
        transactionValidationService.validateTransactionForProcessing(transaction.getTransactionStatus());
        transaction.setTransactionStatus(TransactionStatus.FAILED);
        transaction.setRejectionReason(rejectionReason);
    }
}
