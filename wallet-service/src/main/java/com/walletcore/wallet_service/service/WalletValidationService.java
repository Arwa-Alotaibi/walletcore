package com.walletcore.wallet_service.service;

import com.walletcore.wallet_service.dto.TransferRequestDto;
import com.walletcore.wallet_service.enums.TransactionType;
import com.walletcore.wallet_service.enums.WalletStatus;
import com.walletcore.wallet_service.exception.ConflictException;
import com.walletcore.wallet_service.exception.ResourceNotFoundException;
import com.walletcore.wallet_service.model.Wallet;
import com.walletcore.wallet_service.repository.WalletRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;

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

    public void validateActiveWallet(WalletStatus senderWalletStatus, WalletStatus receiverWalletStatus ){
        validateActiveWallet( senderWalletStatus);
        validateActiveWallet( receiverWalletStatus);
    }

    public void validateSufficientBalance(BigDecimal amount , BigDecimal balance){
        if(amount.compareTo(balance) > 0){
            throw new ConflictException("Insufficient wallet balance " );
        }
    }


    public void validateActiveWallet(WalletStatus walletStatus){
        if(!WalletStatus.ACTIVE.equals(walletStatus)){
            throw new ConflictException("Operation  is not allowed for wallet status: " + walletStatus);
        }
    }

    public void validateTransfer(Wallet senderWallet,
                                 Wallet receiverWallet,
                                 BigDecimal amount){
        validateActiveWallet(senderWallet.getWalletStatus(), receiverWallet.getWalletStatus());
        BigDecimal balance = senderWallet.getBalance();
        validateSufficientBalance(amount , balance);
    }

}
