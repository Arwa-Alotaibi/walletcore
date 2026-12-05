package com.walletcore.wallet_service.mapper;

import com.walletcore.wallet_service.dto.CreateWalletResponse;
import com.walletcore.wallet_service.model.Wallet;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class WalletMapper {
    private final ModelMapper modelMapper;

    public WalletMapper(ModelMapper modelMapper){
        this.modelMapper = modelMapper;
    }

    public CreateWalletResponse mapToResponse(Wallet wallet){
        CreateWalletResponse walletResponse = modelMapper.map(wallet, CreateWalletResponse.class);
        walletResponse.setUserId(wallet.getUser().getUserId());
        return walletResponse;
    }
}
