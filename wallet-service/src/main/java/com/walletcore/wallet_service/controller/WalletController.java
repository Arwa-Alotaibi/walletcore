package com.walletcore.wallet_service.controller;


import com.walletcore.wallet_service.dto.CreateWalletRequest;
import com.walletcore.wallet_service.dto.CreateWalletResponse;
import com.walletcore.wallet_service.service.WalletService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/wallets")
public class WalletController {
    private final WalletService walletService;
    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    @PostMapping
    public ResponseEntity<CreateWalletResponse> createWallet(@Valid @RequestBody CreateWalletRequest createWalletRequest){
        CreateWalletResponse walletResponse = walletService.createWallet(createWalletRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(walletResponse);
    }

    @GetMapping("/{walletId}")
    public ResponseEntity<CreateWalletResponse> getWalletDetails(@PathVariable Long walletId){
        CreateWalletResponse walletResponse = walletService.getWalletDetails(walletId);
        return ResponseEntity.ok(walletResponse);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<CreateWalletResponse> getWalletByUserId(@PathVariable Long userId){
        CreateWalletResponse walletResponse = walletService.getWalletByUserId(userId);
        return ResponseEntity.ok(walletResponse);
    }

}
