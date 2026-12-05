package com.walletcore.wallet_service.service;

import com.walletcore.wallet_service.enums.WalletStatus;
import com.walletcore.wallet_service.exception.ConflictException;
import com.walletcore.wallet_service.repository.WalletRepository;
import org.springframework.stereotype.Service;

@Service
public class WalletValidationService {
    private final WalletRepository walletRepository;

    public WalletValidationService(
           WalletRepository walletRepository){
        this.walletRepository = walletRepository;
    }


    public void validateWalletCreation(Long userId){
        boolean walletExists = walletRepository.existsByUser_UserId(userId);
        if(walletExists){
            throw new ConflictException("User already has a wallet");
        }
    }

    public void  validateWalletForTopUp(WalletStatus walletStatus){
        if(!WalletStatus.ACTIVE.equals(walletStatus)&& !WalletStatus.PENDING_ACTIVATION.equals(walletStatus)){
            throw new ConflictException("Top-up is not allowed for wallet status: " + walletStatus);

        }
    }
}
