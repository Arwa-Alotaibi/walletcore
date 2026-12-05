package com.walletcore.wallet_service.service;

import com.walletcore.wallet_service.dto.CreateWalletRequest;
import com.walletcore.wallet_service.dto.CreateWalletResponse;
import com.walletcore.wallet_service.exception.ResourceNotFoundException;
import com.walletcore.wallet_service.mapper.WalletMapper;
import com.walletcore.wallet_service.model.User;
import com.walletcore.wallet_service.model.Wallet;
import com.walletcore.wallet_service.repository.UserRepository;
import com.walletcore.wallet_service.repository.WalletRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

@Service
public class WalletServiceImpl implements WalletService{

    private final WalletRepository walletRepository;
    private final UserRepository userRepository;
    private final UserValidationService userValidationService;
    private final WalletValidationService walletValidationService;
    private final WalletMapper walletMapper;

    public WalletServiceImpl(WalletRepository walletRepository,
                             UserRepository userRepository,
                             UserValidationService userValidationService,
                             WalletValidationService walletValidationService,
                             WalletMapper walletMapper) {
        this.walletRepository = walletRepository;
        this.userRepository = userRepository;
        this.userValidationService = userValidationService;
        this.walletValidationService = walletValidationService;
        this.walletMapper = walletMapper;
    }


    @Override
    @Transactional
    public CreateWalletResponse createWallet(CreateWalletRequest createWalletRequest) {
        User user = userRepository.findById(createWalletRequest.getUserId())
                .orElseThrow(()-> new ResourceNotFoundException("User not found"));
        userValidationService.validateUserIsActive(user.getUserStatus());
        walletValidationService.validateWalletCreation(user.getUserId());
        Wallet wallet = Wallet.builder()
                .user(user)
                .build();
        Wallet savedWallet = walletRepository.save(wallet);
        return walletMapper.mapToResponse(savedWallet);
    }

    @Override
    @Transactional(readOnly = true)
    public CreateWalletResponse getWalletDetails(Long walletId) {
        Wallet wallet = walletRepository.findById(walletId)
                .orElseThrow(()-> new ResourceNotFoundException("wallet id not found"));
        return walletMapper.mapToResponse(wallet);
    }

    @Override
    @Transactional(readOnly = true)
    public CreateWalletResponse getWalletByUserId(Long userId) {
        Wallet wallet = walletRepository.findByUser_UserId(userId)
                .orElseThrow(()->new ResourceNotFoundException("not found"));
            return walletMapper.mapToResponse(wallet);
        }
    }
