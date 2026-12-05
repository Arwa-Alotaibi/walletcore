package com.walletcore.wallet_service.mapper;


import com.walletcore.wallet_service.dto.TopUpResponse;
import com.walletcore.wallet_service.model.Transaction;
import com.walletcore.wallet_service.model.Wallet;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class TransactionMapper {
    private final ModelMapper mapper;

    public TransactionMapper(ModelMapper mapper) {
        this.mapper = mapper;
    }

    public TopUpResponse mapToResponse(Transaction transaction){
        TopUpResponse topUpResponse = mapper.map(transaction,TopUpResponse.class);
        Wallet wallet = transaction.getReceiverWallet();
        topUpResponse.setWalletId(wallet.getWalletId());
        topUpResponse.setBalanceAfter(wallet.getBalance());
        topUpResponse.setWalletStatus(wallet.getWalletStatus());
        return topUpResponse;
    }
}
