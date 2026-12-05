package com.walletcore.wallet_service.service;

import com.walletcore.wallet_service.enums.TransactionStatus;
import com.walletcore.wallet_service.enums.UserStatus;
import com.walletcore.wallet_service.exception.ConflictException;
import com.walletcore.wallet_service.exception.HandleArgumentException;
import com.walletcore.wallet_service.exception.ResourceNotFoundException;
import com.walletcore.wallet_service.model.User;
import com.walletcore.wallet_service.model.Wallet;
import com.walletcore.wallet_service.repository.TransactionRepository;
import com.walletcore.wallet_service.repository.UserRepository;
import com.walletcore.wallet_service.repository.WalletRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class UserValidationService {
    private final UserRepository userRepository;
    private final WalletRepository walletRepository;
    private final TransactionRepository transactionRepository;

    public UserValidationService(UserRepository userRepository
            ,WalletRepository walletRepository
           ,TransactionRepository transactionRepository){
        this.userRepository = userRepository;
        this.walletRepository= walletRepository;
        this.transactionRepository = transactionRepository;
    }

    public void validateUserRegistration(String email , Long nationalId){
        boolean nationalIdExists = userRepository.existsByNationalId(nationalId);
        boolean emailExists = userRepository.existsByEmail(email);
        if(nationalIdExists || emailExists ){
            throw new ConflictException("User already exists");
        }
    }

    public void validateUserIsActive(UserStatus userStatus){
        boolean isActive = UserStatus.ACTIVE.equals(userStatus);
        if(!isActive){
            throw new HandleArgumentException("User account is not active");
        }
    }

    public void validateEmailAvailability(String email){
        boolean emailExists = userRepository.existsByEmail(email);
        if(emailExists){
            throw new ConflictException("Email already exists");
        }
    }

    public void validateUserDeactivation(User user){
        UserStatus userStatus = user.getUserStatus();
        if(UserStatus.INACTIVE.equals(userStatus)){
            throw new ConflictException("User account is already inactive");
        }
        if(UserStatus.SUSPENDED.equals(userStatus)){
            throw new ConflictException("User account is suspended");
        }
        Optional<Wallet> wallet =
                walletRepository.findByUser_UserId(user.getUserId());
        wallet.ifPresent(existingWallet -> {
            if(existingWallet.getBalance().compareTo(BigDecimal.ZERO) > 0){
                throw new ConflictException("Wallet has a remaining balance");
            }
                    boolean hasPendingTransactions =
                            transactionRepository.existsPendingTransactions(
                                    existingWallet.getWalletId(),
                                    List.of(
                                            TransactionStatus.PENDING,
                                            TransactionStatus.IN_PROGRESS
                                    )
                            );
            if(hasPendingTransactions){
                throw new ConflictException("Wallet has pending or in-progress transactions");

            }
        }
        );


    }

}
