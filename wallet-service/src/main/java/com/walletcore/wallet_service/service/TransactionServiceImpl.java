package com.walletcore.wallet_service.service;

import com.walletcore.wallet_service.dto.*;
import com.walletcore.wallet_service.enums.TransactionType;
import com.walletcore.wallet_service.exception.ConflictException;
import com.walletcore.wallet_service.exception.ResourceNotFoundException;
import com.walletcore.wallet_service.mapper.TransactionMapper;
import com.walletcore.wallet_service.model.Transaction;
import com.walletcore.wallet_service.model.Wallet;
import com.walletcore.wallet_service.repository.TransactionRepositoryCustom;
import com.walletcore.wallet_service.repository.WalletRepository;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.function.Function;

@Service
public class TransactionServiceImpl implements TransactionService{

   private final TransactionRecordService transactionRecordService;
   private final FinancialProcessingService financialProcessingService;
   private final TransactionRepositoryCustom transactionRepositoryCustom;
   private final TransactionMapper transactionMapper;
   private final WalletRepository walletRepository;


    public TransactionServiceImpl(TransactionRecordService transactionRecordService
            , FinancialProcessingService financialProcessingService,
             TransactionRepositoryCustom transactionRepositoryCustom,
            TransactionMapper transactionMapper,
             WalletRepository walletRepository) {
        this.transactionRecordService = transactionRecordService;
        this.financialProcessingService = financialProcessingService;
        this.transactionRepositoryCustom = transactionRepositoryCustom;
        this.transactionMapper = transactionMapper;
        this.walletRepository = walletRepository;
    }

    @Override
    public WalletTransactionResponse topUp(Long walletId, WalletAmountRequest walletAmountRequest) {
        Long transactionId = transactionRecordService.
                createPendingTransaction(walletId, null,walletAmountRequest.getAmount(), TransactionType.TOP_UP);
        return executeTransaction(transactionId,
                financialProcessingService::processTopUp);
    }

    @Override
    public WalletTransactionResponse transfer(TransferRequestDto transferRequestDto){
        Long transactionId = transactionRecordService.
                createPendingTransaction(transferRequestDto.getReceiverWalletId(), transferRequestDto.getSenderWalletId(), transferRequestDto.getAmount(), TransactionType.TRANSFER);
        return executeTransaction(transactionId,financialProcessingService::processTransfer);
    }

    @Override
    public WalletTransactionResponse withdraw(Long walletId, WalletAmountRequest walletAmountRequest) {
        Long transactionId = transactionRecordService.
                createPendingTransaction(null, walletId,walletAmountRequest.getAmount(), TransactionType.WITHDRAWAL);
        return executeTransaction(transactionId,financialProcessingService::processWithdrawal);
    }

    private WalletTransactionResponse  executeTransaction(Long transactionId,
                                                          Function<Long, WalletTransactionResponse> processor){
        try {
            return processor.apply(transactionId);
        }catch (ConflictException exception) {
            transactionRecordService.markAsRejected(transactionId,exception.getMessage());
            throw exception;
        }
        catch (RuntimeException exception) {
            transactionRecordService.markAsFailed(
                    transactionId, "Transaction processing failed");
            throw exception;
        }

    }


    @Override
    @Transactional(readOnly = true)
    public TransactionSearchResponse searchTransactions(TransactionSearchRequest transactionSearchRequest , Long walletId){
        Wallet wallet = walletRepository.findById(walletId)
                .orElseThrow(()-> new ResourceNotFoundException("wallet id not found"));
        Page <Transaction> transactions = transactionRepositoryCustom.searchTransactions(transactionSearchRequest,wallet.getWalletId());
        Page<WalletTransactionResponse> transactionResponses =
                transactions.map(transactionMapper::mapToResponse);
        return TransactionSearchResponse.builder()
                .walletTransactionResponses(transactionResponses.getContent())
                .totalElements(transactions.getTotalElements())
                .totalPages(transactions.getTotalPages())
                .page(transactions.getNumber())
                .size(transactions.getSize())
                .first(transactions.isFirst())
                .last(transactions.isLast())
                .build();
    }
}
