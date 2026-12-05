package com.walletcore.wallet_service.controller;


import com.walletcore.wallet_service.dto.TopUpRequest;
import com.walletcore.wallet_service.dto.TopUpResponse;
import com.walletcore.wallet_service.service.TransactionService;
import jakarta.validation.Valid;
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
    public ResponseEntity<TopUpResponse> topUp(@PathVariable Long walletId ,
                                               @Valid @RequestBody TopUpRequest topUpRequest){
        TopUpResponse topUpResponse= transactionService.topUp(walletId,
                topUpRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(topUpResponse);
    }
}
