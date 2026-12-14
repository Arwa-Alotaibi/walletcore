package com.walletcore.wallet_service.service;

import com.walletcore.wallet_service.dto.WalletTransactionResponse;
import com.walletcore.wallet_service.enums.TransactionStatus;
import com.walletcore.wallet_service.enums.TransactionType;
import com.walletcore.wallet_service.enums.WalletStatus;
import com.walletcore.wallet_service.exception.ResourceNotFoundException;
import com.walletcore.wallet_service.mapper.TransactionMapper;
import com.walletcore.wallet_service.model.Transaction;
import com.walletcore.wallet_service.model.Wallet;
import com.walletcore.wallet_service.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;

@Service
public class FinancialProcessingService {

    private final WalletValidationService walletValidationService;
    private final TransactionRepository transactionRepository;
    private final UserValidationService userValidationService;
    private final TransactionMapper transactionMapper;
    private final TransactionValidationService transactionValidationService;

    public FinancialProcessingService(
                                  WalletValidationService walletValidationService,
                                  TransactionRepository transactionRepository,
                                  UserValidationService userValidationService,
                                  TransactionMapper transactionMapper, TransactionValidationService transactionValidationService) {
        this.walletValidationService = walletValidationService;
        this.transactionRepository = transactionRepository;
        this.userValidationService = userValidationService;
        this.transactionMapper = transactionMapper;
        this.transactionValidationService = transactionValidationService;
    }

    @Transactional
    public WalletTransactionResponse processTopUp(Long transactionId){
        Transaction transaction = getPendingTransaction(transactionId);
        transactionValidationService.validateTransactionForTopUp(transaction.getTransactionType());
            Wallet wallet = transaction.getReceiverWallet();
            userValidationService.validateUserIsActive(wallet.getUser().getUserStatus());
            walletValidationService.validateWalletForTopUp(wallet.getWalletStatus());
            BigDecimal newBalance = wallet.getBalance().add(transaction.getAmount());
            wallet.setBalance(newBalance);
            wallet.setWalletStatus(WalletStatus.ACTIVE);
            transaction.setTransactionStatus(TransactionStatus.COMPLETED);
        return transactionMapper.mapToResponse(transaction);
    }

    @Transactional
    public WalletTransactionResponse processWithdrawal(Long transactionId){
        Transaction transaction = getPendingTransaction(transactionId);

        if(!TransactionType.WITHDRAWAL.equals(transaction.getTransactionType())){
            throw new IllegalStateException("Invalid transaction type");
        }
        Wallet senderWallet = transaction.getSenderWallet() ;
        userValidationService.validateUserIsActive(senderWallet.getUser().getUserStatus());
        walletValidationService.validateActiveWallet(senderWallet.getWalletStatus());
        walletValidationService.validateSufficientBalance(transaction.getAmount(),senderWallet.getBalance());
        BigDecimal newBalance = senderWallet.getBalance().subtract(transaction.getAmount());
        senderWallet.setBalance(newBalance);
        transaction.setTransactionStatus(TransactionStatus.COMPLETED);
        return transactionMapper.mapToResponse(transaction);

    }

    @Transactional
    public WalletTransactionResponse processTransfer(Long transactionId){
        Transaction transaction = getPendingTransaction(transactionId);
        if(!TransactionType.TRANSFER.equals(transaction.getTransactionType())){
            throw new IllegalStateException("Invalid transaction type");
        }
        Wallet senderWallet = transaction.getSenderWallet() ;
        userValidationService.validateUserIsActive(senderWallet.getUser().getUserStatus());

        Wallet receiverWallet = transaction.getReceiverWallet() ;
        userValidationService.validateUserIsActive(receiverWallet.getUser().getUserStatus());
        walletValidationService.validateTransfer(senderWallet,receiverWallet,transaction.getAmount());
        BigDecimal senderBalanceAfterTransfer = senderWallet.getBalance().subtract(transaction.getAmount());
        BigDecimal receiverBalanceAfterTransfer = receiverWallet.getBalance().add(transaction.getAmount());
        senderWallet.setBalance(senderBalanceAfterTransfer);
        receiverWallet.setBalance(receiverBalanceAfterTransfer);
        transaction.setTransactionStatus(TransactionStatus.COMPLETED);
        return transactionMapper.mapToResponse(transaction);
    }


    private Transaction getPendingTransaction(Long transactionId){
        Transaction transaction = transactionRepository.findById(transactionId)
                .orElseThrow(()->new ResourceNotFoundException("transaction id not found"));
        transactionValidationService.validateTransactionIsPending(transaction.getTransactionStatus());
        return transaction;
    }
}
