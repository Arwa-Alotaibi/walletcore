package com.walletcore.wallet_service.service;

import com.walletcore.wallet_service.dto.TopUpRequest;
import com.walletcore.wallet_service.dto.TopUpResponse;
import com.walletcore.wallet_service.exception.ConflictException;
import org.springframework.stereotype.Service;

@Service
public class TransactionServiceImpl implements TransactionService{

   private final TransactionRecordService transactionRecordService;
   private final FinancialProcessingService financialProcessingService;

    public TransactionServiceImpl(TransactionRecordService transactionRecordService, FinancialProcessingService financialProcessingService) {
        this.transactionRecordService = transactionRecordService;
        this.financialProcessingService = financialProcessingService;
    }

    @Override
    public TopUpResponse topUp(Long walletId, TopUpRequest topUpRequest) {
        Long transactionId = transactionRecordService.
                createPendingTransaction(walletId,topUpRequest);
      try{
          return financialProcessingService.processTopUp(transactionId);
      } catch (ConflictException exception) {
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
