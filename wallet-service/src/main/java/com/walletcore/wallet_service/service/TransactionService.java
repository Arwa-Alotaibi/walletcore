package com.walletcore.wallet_service.service;

import com.walletcore.wallet_service.dto.TopUpRequest;
import com.walletcore.wallet_service.dto.TopUpResponse;
import org.springframework.stereotype.Service;

@Service
public interface TransactionService {
    TopUpResponse topUp(Long walletId, TopUpRequest topUpRequest);
}
