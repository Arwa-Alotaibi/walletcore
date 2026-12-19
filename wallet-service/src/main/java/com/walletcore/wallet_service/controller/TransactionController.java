package com.walletcore.wallet_service.controller;


import com.walletcore.wallet_service.dto.*;
import com.walletcore.wallet_service.service.TransactionService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/wallets")
public class TransactionController {
    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping("/{walletId}/top-up")
    public ResponseEntity<WalletTransactionResponse> topUp(@PathVariable Long walletId ,
                                                           @Valid @RequestBody WalletAmountRequest walletAmountRequest){
        WalletTransactionResponse walletTransactionResponse = transactionService.topUp(walletId,
                walletAmountRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(walletTransactionResponse);
    }

    @PostMapping("/{walletId}/withdrawal")
    public ResponseEntity<WalletTransactionResponse> withdrawal(@PathVariable Long walletId ,
                                                           @Valid @RequestBody WalletAmountRequest walletAmountRequest){
        WalletTransactionResponse walletTransactionResponse = transactionService.withdraw(walletId,
                walletAmountRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(walletTransactionResponse);
    }

    @PostMapping("/transfer")
    public ResponseEntity<WalletTransactionResponse> transfer(@Valid @RequestBody TransferRequestDto transferRequestDto){
        WalletTransactionResponse walletTransactionResponse = transactionService.transfer(transferRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(walletTransactionResponse);
    }

    @GetMapping("/search/{walletId}")
    public ResponseEntity<TransactionSearchResponse> searchTransactions(@PathVariable @Positive Long walletId,
                                                              @Valid @ModelAttribute TransactionSearchRequest transactionSearchRequest){
        TransactionSearchResponse transactions = transactionService.searchTransactions(transactionSearchRequest,walletId);
        return ResponseEntity.ok(transactions);
    }


}
