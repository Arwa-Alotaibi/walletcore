package com.walletcore.wallet_service.service;

import com.walletcore.wallet_service.dto.TransferRequestDto;
import com.walletcore.wallet_service.dto.WalletAmountRequest;
import com.walletcore.wallet_service.dto.WalletTransactionResponse;
import com.walletcore.wallet_service.enums.TransactionType;
import com.walletcore.wallet_service.exception.ConflictException;
import org.springframework.stereotype.Service;
import java.util.function.Function;

@Service
public class TransactionServiceImpl implements TransactionService{

   private final TransactionRecordService transactionRecordService;
   private final FinancialProcessingService financialProcessingService;

    public TransactionServiceImpl(TransactionRecordService transactionRecordService, FinancialProcessingService financialProcessingService) {
        this.transactionRecordService = transactionRecordService;
        this.financialProcessingService = financialProcessingService;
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
}
