package com.walletcore.wallet_service.service;

import com.walletcore.wallet_service.dto.CreateWalletRequest;
import com.walletcore.wallet_service.dto.CreateWalletResponse;
import org.springframework.stereotype.Service;

@Service
public interface WalletService {
    CreateWalletResponse createWallet(CreateWalletRequest createWalletRequest);
    CreateWalletResponse getWalletDetails(Long walletId);
    CreateWalletResponse getWalletByUserId(Long userId);
}
